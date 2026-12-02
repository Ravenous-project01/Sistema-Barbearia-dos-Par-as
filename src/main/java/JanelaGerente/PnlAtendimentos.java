package JanelaGerente;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import ui.*;

import javax.swing.JTable;

/** Histórico de atendimentos. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlAtendimentos extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private CampoTexto txtCliente;
	private CampoTexto txtBarbeiro;
	private CampoTexto txtServico;
	private CampoTexto txtRealizacao;
	private CampoTexto txtSituacao;
	private JTextArea txaObservacoes;

	public PnlAtendimentos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Histórico de atendimentos");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Atendimentos realizados por todos os barbeiros.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);

		Cartao cardTabela = new Cartao();
		cardTabela.setLayout(null);
		cardTabela.setBounds(26, 86, 692, 650);
		this.add(cardTabela);

		txtBusca = new CampoTexto();
		txtBusca.setDica("Buscar...");
		txtBusca.setBounds(16, 14, 230, 32);
		cardTabela.add(txtBusca);

		cmbFiltro = new JComboBox<String>();
		cmbFiltro.setModel(new DefaultComboBoxModel<String>(new String[] {"Todos", "Realizado", "Em andamento", "Não compareceu"}));
		cmbFiltro.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbFiltro.setBackground(Color.WHITE);
		cmbFiltro.setBounds(256, 14, 170, 32);
		cardTabela.add(cmbFiltro);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new LineBorder(new Color(214, 220, 229)));
		scrollPane.setBounds(16, 58, 660, 552);
		cardTabela.add(scrollPane);

		table = new TabelaPadrao();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"1", "#6", "João Pedro Almeida", "Rafael Lima", "Corte masculino", "06/10/2026", "Realizado", "Degradê baixo, máquina 1 nas laterais"},
				{"2", "#5", "João Pedro Almeida", "Bruno Costa", "Barba", "20/10/2026", "Realizado", "Barba desenhada; pediu mais curta na próxima"},
				{"3", "#7", "Carlos Eduardo Reis", "Diego Santos", "Corte masculino", "03/11/2026", "Realizado", "Corte clássico na tesoura"},
				{"4", "#8", "Lucas Mendes", "Rafael Lima", "Sobrancelha", "19/10/2026", "Não compareceu", "Cancelado pelo cliente em cima da hora"},
			},
			new String[] {"ID", "Agendamento", "Cliente", "Barbeiro", "Serviço", "Realização", "Situação", "Observações"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(116);
		table.getColumnModel().getColumn(2).setPreferredWidth(158);
		table.getColumnModel().getColumn(3).setPreferredWidth(109);
		table.getColumnModel().getColumn(4).setPreferredWidth(130);
		table.getColumnModel().getColumn(5).setPreferredWidth(108);
		table.getColumnModel().getColumn(6).setPreferredWidth(138);
		table.getColumnModel().getColumn(7).setMinWidth(0);
		table.getColumnModel().getColumn(7).setPreferredWidth(0);
		table.getColumnModel().getColumn(7).setMaxWidth(0);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 620, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 86, 290, 650);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Detalhes");
		lblFormTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblFormTitulo.setForeground(new Color(30, 41, 59));
		lblFormTitulo.setBounds(16, 12, 250, 22);
		cardForm.add(lblFormTitulo);
		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCliente.setForeground(new Color(100, 116, 139));
		lblCliente.setBounds(16, 46, 258, 16);
		cardForm.add(lblCliente);
		txtCliente = new CampoTexto();
		txtCliente.setName("Cliente");
		txtCliente.setEditable(false);
		txtCliente.setBackground(new Color(240, 243, 247));
		txtCliente.setBounds(16, 63, 258, 30);
		cardForm.add(txtCliente);

		JLabel lblBarbeiro = new JLabel("Barbeiro");
		lblBarbeiro.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblBarbeiro.setForeground(new Color(100, 116, 139));
		lblBarbeiro.setBounds(16, 108, 258, 16);
		cardForm.add(lblBarbeiro);
		txtBarbeiro = new CampoTexto();
		txtBarbeiro.setName("Barbeiro");
		txtBarbeiro.setEditable(false);
		txtBarbeiro.setBackground(new Color(240, 243, 247));
		txtBarbeiro.setBounds(16, 125, 258, 30);
		cardForm.add(txtBarbeiro);

		JLabel lblServico = new JLabel("Serviço");
		lblServico.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblServico.setForeground(new Color(100, 116, 139));
		lblServico.setBounds(16, 170, 258, 16);
		cardForm.add(lblServico);
		txtServico = new CampoTexto();
		txtServico.setName("Serviço");
		txtServico.setEditable(false);
		txtServico.setBackground(new Color(240, 243, 247));
		txtServico.setBounds(16, 187, 258, 30);
		cardForm.add(txtServico);

		JLabel lblRealizacao = new JLabel("Realização");
		lblRealizacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblRealizacao.setForeground(new Color(100, 116, 139));
		lblRealizacao.setBounds(16, 232, 258, 16);
		cardForm.add(lblRealizacao);
		txtRealizacao = new CampoTexto();
		txtRealizacao.setName("Realização");
		txtRealizacao.setEditable(false);
		txtRealizacao.setBackground(new Color(240, 243, 247));
		txtRealizacao.setBounds(16, 249, 258, 30);
		cardForm.add(txtRealizacao);

		JLabel lblSituacao = new JLabel("Situação");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(100, 116, 139));
		lblSituacao.setBounds(16, 294, 258, 16);
		cardForm.add(lblSituacao);
		txtSituacao = new CampoTexto();
		txtSituacao.setName("Situação");
		txtSituacao.setEditable(false);
		txtSituacao.setBackground(new Color(240, 243, 247));
		txtSituacao.setBounds(16, 311, 258, 30);
		cardForm.add(txtSituacao);

		JLabel lblObservacoes = new JLabel("Observações");
		lblObservacoes.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblObservacoes.setForeground(new Color(100, 116, 139));
		lblObservacoes.setBounds(16, 356, 258, 16);
		cardForm.add(lblObservacoes);
		JScrollPane spObservacoes = new JScrollPane();
		spObservacoes.setBorder(new LineBorder(new Color(214, 220, 229), 1, true));
		spObservacoes.setBounds(16, 373, 258, 80);
		cardForm.add(spObservacoes);
		txaObservacoes = new JTextArea();
		txaObservacoes.setName("Observações");
		txaObservacoes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		txaObservacoes.setLineWrap(true);
		txaObservacoes.setWrapStyleWord(true);
		spObservacoes.setViewportView(txaObservacoes);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.somenteLeitura();
		ctrl.busca(txtBusca, cmbFiltro, 6);
		ctrl.campoLeitura(txtCliente, 2);
		ctrl.campoLeitura(txtBarbeiro, 3);
		ctrl.campoLeitura(txtServico, 4);
		ctrl.campoLeitura(txtRealizacao, 5);
		ctrl.campoLeitura(txtSituacao, 6);
		ctrl.campo(txaObservacoes, 7);
	}
}
