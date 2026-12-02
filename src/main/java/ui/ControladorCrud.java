package ui;

import java.awt.Color;
import java.util.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;
import javax.swing.text.JTextComponent;

/**
 * Lógica de "lista + formulário", separada do desenho para que as telas continuem editáveis no WindowBuilder.
 * Cada tela cria o controlador no método configurar() e liga a tabela, os campos e os botões.
 * Os dados ficam em memória por enquanto; para usar o banco, troque o salvar()/executar() por chamadas ao DAO.
 */
public class ControladorCrud {

	/** Regra de negócio executada antes de salvar. Retorne uma mensagem de erro, ou null se estiver ok. */
	public interface Regra {
		String aplicar(Object[] linha, DefaultTableModel modelo, int linhaEditada);
	}

	private static class Vinculo {
		JComponent comp;
		int coluna;
		boolean leitura;
	}

	private static class Acao {
		JButton botao;
		int coluna;
		String valor;
		String[] permitidos;
	}

	private final JTable tabela;
	private DefaultTableModel modelo;
	private final JLabel status;
	private final List<Vinculo> vinculos = new ArrayList<Vinculo>();
	private final List<Acao> acoes = new ArrayList<Acao>();
	private final Map<Integer, Object> padroes = new HashMap<Integer, Object>();
	private Regra regra;
	private TableRowSorter<DefaultTableModel> sorter;
	private JTextField busca;
	private JComboBox<?> filtro;
	private int colFiltro = -1;
	private boolean somenteLeitura;

	public ControladorCrud(JTable tabela, JLabel status) {
		this.tabela = tabela;
		this.modelo = (DefaultTableModel) tabela.getModel();
		this.status = status;
		tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabela.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) carregarSelecionado();
			}
		});
	}

	// ---------- ligações ----------
	/** Usa um modelo compartilhado entre telas (mantém as colunas desenhadas). Chame antes de busca(). */
	public ControladorCrud modeloCompartilhado(DefaultTableModel m) {
		tabela.setAutoCreateColumnsFromModel(false);
		tabela.setModel(m);
		modelo = m;
		return this;
	}

	public ControladorCrud busca(JTextField campoBusca, JComboBox<?> comboFiltro, int colunaFiltro) {
		busca = campoBusca;
		filtro = comboFiltro;
		colFiltro = colunaFiltro;
		sorter = new TableRowSorter<DefaultTableModel>(modelo);
		tabela.setRowSorter(sorter);
		if (busca != null) busca.getDocument().addDocumentListener(new DocumentListener() {
			public void insertUpdate(DocumentEvent e) { aplicarFiltro(); }
			public void removeUpdate(DocumentEvent e) { aplicarFiltro(); }
			public void changedUpdate(DocumentEvent e) { aplicarFiltro(); }
		});
		if (filtro != null) filtro.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent e) { aplicarFiltro(); }
		});
		return this;
	}

	public ControladorCrud campo(JComponent comp, int coluna) {
		return vincular(comp, coluna, false);
	}

	public ControladorCrud campoLeitura(JComponent comp, int coluna) {
		return vincular(comp, coluna, true);
	}

	private ControladorCrud vincular(JComponent comp, int coluna, boolean leitura) {
		Vinculo v = new Vinculo();
		v.comp = comp;
		v.coluna = coluna;
		v.leitura = leitura;
		vinculos.add(v);
		if (somenteLeitura) travar(v);
		return this;
	}

	/** Torna a tela apenas de consulta: o formulário mostra os detalhes, mas não edita. */
	public ControladorCrud somenteLeitura() {
		somenteLeitura = true;
		for (Vinculo v : vinculos) travar(v);
		return this;
	}

	private void travar(Vinculo v) {
		if (v.comp instanceof JComboBox) v.comp.setEnabled(false);
		else if (v.comp instanceof JTextComponent) ((JTextComponent) v.comp).setEditable(false);
	}

	public ControladorCrud botaoNovo(JButton b) {
		b.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent e) { novo(); }
		});
		return this;
	}

	public ControladorCrud botaoSalvar(JButton b) {
		b.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent e) { salvar(); }
		});
		return this;
	}

	/** Botão que muda a situação do registro selecionado (ex.: Desativar, Cancelar, Confirmar). */
	public ControladorCrud acao(JButton b, int coluna, String valor, String... permitidos) {
		final Acao a = new Acao();
		a.botao = b;
		a.coluna = coluna;
		a.valor = valor;
		a.permitidos = permitidos.length == 0 ? null : permitidos;
		acoes.add(a);
		b.setEnabled(false);
		b.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent e) { executar(a); }
		});
		return this;
	}

	public ControladorCrud padrao(int coluna, Object valor) {
		padroes.put(coluna, valor);
		return this;
	}

	public ControladorCrud regra(Regra r) {
		regra = r;
		return this;
	}

	// ---------- comportamento ----------
	private void aplicarFiltro() {
		if (sorter == null) return;
		final String q = busca == null ? "" : busca.getText().trim().toLowerCase();
		final String f = filtro == null ? null : String.valueOf(filtro.getSelectedItem());
		sorter.setRowFilter(new RowFilter<DefaultTableModel, Integer>() {
			@Override
			public boolean include(Entry<? extends DefaultTableModel, ? extends Integer> e) {
				if (f != null && colFiltro >= 0 && !f.startsWith("Todos") && !String.valueOf(e.getValue(colFiltro)).equals(f)) return false;
				if (q.isEmpty()) return true;
				for (int i = 0; i < e.getValueCount(); i++)
					if (String.valueOf(e.getValue(i)).toLowerCase().contains(q)) return true;
				return false;
			}
		});
	}

	private int linhaSelecionada() {
		int v = tabela.getSelectedRow();
		return v < 0 ? -1 : tabela.convertRowIndexToModel(v);
	}

	private String valor(Vinculo c) {
		if (c.comp instanceof JComboBox) {
			Object o = ((JComboBox<?>) c.comp).getSelectedItem();
			return o == null ? "" : o.toString();
		}
		return ((JTextComponent) c.comp).getText().trim();
	}

	@SuppressWarnings("unchecked")
	private void definir(Vinculo c, Object v) {
		String s = v == null ? "" : v.toString();
		if (c.comp instanceof JComboBox) {
			JComboBox<Object> cb = (JComboBox<Object>) c.comp;
			boolean existe = false;
			for (int i = 0; i < cb.getItemCount(); i++) if (String.valueOf(cb.getItemAt(i)).equals(s)) existe = true;
			if (!existe && !s.isEmpty()) cb.addItem(s);
			cb.setSelectedItem(s);
		} else ((JTextComponent) c.comp).setText(s);
	}

	private void carregarSelecionado() {
		int m = linhaSelecionada();
		if (m >= 0) for (Vinculo c : vinculos) if (c.coluna >= 0) definir(c, modelo.getValueAt(m, c.coluna));
		atualizarAcoes();
	}

	private void atualizarAcoes() {
		boolean sel = linhaSelecionada() >= 0;
		for (Acao a : acoes) a.botao.setEnabled(sel);
	}

	private void novo() {
		tabela.clearSelection();
		for (Vinculo c : vinculos) {
			if (c.comp instanceof JComboBox) {
				if (((JComboBox<?>) c.comp).getItemCount() > 0) ((JComboBox<?>) c.comp).setSelectedIndex(0);
			} else ((JTextComponent) c.comp).setText("");
			if (c.leitura && c.coluna == 0) definir(c, proximoId());
		}
		for (Vinculo c : vinculos) if (!c.leitura) { c.comp.requestFocusInWindow(); break; }
		mensagem("Preencha os dados e clique em Salvar.", Tema.TEXTO_SUAVE);
		atualizarAcoes();
	}

	private String proximoId() {
		int max = 0;
		for (int i = 0; i < modelo.getRowCount(); i++) {
			try { max = Math.max(max, Integer.parseInt(String.valueOf(modelo.getValueAt(i, 0)).replaceAll("\\D", ""))); }
			catch (NumberFormatException ex) { /* ignora */ }
		}
		return String.valueOf(max + 1);
	}

	private void salvar() {
		int sel = linhaSelecionada();
		Object[] linha = new Object[modelo.getColumnCount()];
		for (int i = 0; i < linha.length; i++) {
			if (sel >= 0) linha[i] = modelo.getValueAt(sel, i);
			else linha[i] = padroes.containsKey(i) ? padroes.get(i) : "";
		}
		if (sel < 0 && "ID".equals(modelo.getColumnName(0))) linha[0] = proximoId();
		for (Vinculo c : vinculos) {
			if (c.coluna < 0 || c.leitura) continue;
			String v = valor(c);
			boolean obrigatorio = !(c.comp instanceof JComboBox) && !(c.comp instanceof JTextArea);
			if (v.isEmpty() && obrigatorio) {
				String nome = c.comp.getName() == null ? "campo" : c.comp.getName();
				mensagem("Preencha o campo \"" + nome + "\".", Tema.PERIGO);
				return;
			}
			linha[c.coluna] = v;
		}
		if (regra != null) {
			String erro = regra.aplicar(linha, modelo, sel);
			if (erro != null) { mensagem(erro, Tema.PERIGO); return; }
		}
		if (sel >= 0) {
			for (int i = 0; i < linha.length; i++) modelo.setValueAt(linha[i], sel, i);
		} else {
			modelo.addRow(linha);
			int v = tabela.convertRowIndexToView(modelo.getRowCount() - 1);
			if (v >= 0) tabela.setRowSelectionInterval(v, v);
		}
		mensagem("Registro salvo com sucesso.", Tema.SUCESSO);
	}

	private void executar(Acao a) {
		int m = linhaSelecionada();
		if (m < 0) { mensagem("Selecione um registro na tabela.", Tema.PERIGO); return; }
		if (a.permitidos != null) {
			String atual = String.valueOf(modelo.getValueAt(m, a.coluna));
			if (!Arrays.asList(a.permitidos).contains(atual)) {
				mensagem("\"" + a.botao.getText() + "\" só vale para: " + String.join(", ", a.permitidos) + ".", Tema.PERIGO);
				return;
			}
		}
		modelo.setValueAt(a.valor, m, a.coluna);
		carregarSelecionado();
		mensagem("Situação atualizada para \"" + a.valor + "\".", Tema.SUCESSO);
	}

	private void mensagem(String texto, Color cor) {
		if (status == null) return;
		status.setText(texto);
		status.setForeground(cor);
	}
}
