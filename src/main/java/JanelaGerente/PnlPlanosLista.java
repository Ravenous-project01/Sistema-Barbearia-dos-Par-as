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

/** Planos de assinatura. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlPlanosLista extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private CampoTexto txtCodigo;
	private CampoTexto txtNome;
	private CampoTexto txtValorR;
	private CampoTexto txtValidadeDias;
	private JTextArea txaDescricao;
	private JTextArea txaCondicoesDeUtilizacao;
	private BotaoArredondado btnSalvarPlano;
	private BotaoArredondado btnNovoPlano;

	public PnlPlanosLista() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 730));

		JLabel lblTitulo = new JLabel("Planos de assinatura");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Valor, validade e condições de utilização de cada plano.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);

		Cartao cardTabela = new Cartao();
		cardTabela.setLayout(null);
		cardTabela.setBounds(26, 86, 692, 620);
		this.add(cardTabela);

		txtBusca = new CampoTexto();
		txtBusca.setDica("Buscar...");
		txtBusca.setBounds(16, 14, 230, 32);
		cardTabela.add(txtBusca);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new LineBorder(new Color(214, 220, 229)));
		scrollPane.setBounds(16, 58, 660, 522);
		cardTabela.add(scrollPane);

		table = new TabelaPadrao();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"1", "Plano Básico", "Cortes mensais para manter o visual", "80,00", "30", "Uso individual; não acumula para o mês seguinte"},
				{"2", "Plano Premium", "Corte ilimitado e barba", "150,00", "30", "Corte ilimitado; barba limitada a 4 por mês"},
				{"3", "Plano Trimestral", "Economia para quem não abre mão", "210,00", "90", "Pagamento único; uso distribuído nos 90 dias"},
			},
			new String[] {"ID", "Nome", "Descrição", "Valor (R$)", "Validade (dias)", "Condições de utilização"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(137);
		table.getColumnModel().getColumn(2).setMinWidth(0);
		table.getColumnModel().getColumn(2).setPreferredWidth(0);
		table.getColumnModel().getColumn(2).setMaxWidth(0);
		table.getColumnModel().getColumn(3).setPreferredWidth(108);
		table.getColumnModel().getColumn(4).setPreferredWidth(151);
		table.getColumnModel().getColumn(5).setMinWidth(0);
		table.getColumnModel().getColumn(5).setPreferredWidth(0);
		table.getColumnModel().getColumn(5).setMaxWidth(0);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 590, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 86, 290, 620);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Plano");
		lblFormTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblFormTitulo.setForeground(new Color(30, 41, 59));
		lblFormTitulo.setBounds(16, 12, 250, 22);
		cardForm.add(lblFormTitulo);
		JLabel lblCodigo = new JLabel("Código");
		lblCodigo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCodigo.setForeground(new Color(100, 116, 139));
		lblCodigo.setBounds(16, 46, 258, 16);
		cardForm.add(lblCodigo);
		txtCodigo = new CampoTexto();
		txtCodigo.setName("Código");
		txtCodigo.setEditable(false);
		txtCodigo.setBackground(new Color(240, 243, 247));
		txtCodigo.setBounds(16, 63, 258, 30);
		cardForm.add(txtCodigo);

		JLabel lblNome = new JLabel("Nome");
		lblNome.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblNome.setForeground(new Color(100, 116, 139));
		lblNome.setBounds(16, 107, 258, 16);
		cardForm.add(lblNome);
		txtNome = new CampoTexto();
		txtNome.setName("Nome");
		txtNome.setDica("Ex.: Plano Premium");
		txtNome.setBounds(16, 124, 258, 30);
		cardForm.add(txtNome);

		JLabel lblValorR = new JLabel("Valor (R$)");
		lblValorR.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblValorR.setForeground(new Color(100, 116, 139));
		lblValorR.setBounds(16, 168, 258, 16);
		cardForm.add(lblValorR);
		txtValorR = new CampoTexto();
		txtValorR.setName("Valor (R$)");
		txtValorR.setDica("0,00");
		txtValorR.setBounds(16, 185, 258, 30);
		cardForm.add(txtValorR);

		JLabel lblValidadeDias = new JLabel("Validade (dias)");
		lblValidadeDias.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblValidadeDias.setForeground(new Color(100, 116, 139));
		lblValidadeDias.setBounds(16, 229, 258, 16);
		cardForm.add(lblValidadeDias);
		txtValidadeDias = new CampoTexto();
		txtValidadeDias.setName("Validade (dias)");
		txtValidadeDias.setDica("30");
		txtValidadeDias.setBounds(16, 246, 258, 30);
		cardForm.add(txtValidadeDias);

		JLabel lblDescricao = new JLabel("Descrição");
		lblDescricao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDescricao.setForeground(new Color(100, 116, 139));
		lblDescricao.setBounds(16, 290, 258, 16);
		cardForm.add(lblDescricao);
		JScrollPane spDescricao = new JScrollPane();
		spDescricao.setBorder(new LineBorder(new Color(214, 220, 229), 1, true));
		spDescricao.setBounds(16, 307, 258, 80);
		cardForm.add(spDescricao);
		txaDescricao = new JTextArea();
		txaDescricao.setName("Descrição");
		txaDescricao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		txaDescricao.setLineWrap(true);
		txaDescricao.setWrapStyleWord(true);
		spDescricao.setViewportView(txaDescricao);

		JLabel lblCondicoesDeUtilizacao = new JLabel("Condições de utilização");
		lblCondicoesDeUtilizacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCondicoesDeUtilizacao.setForeground(new Color(100, 116, 139));
		lblCondicoesDeUtilizacao.setBounds(16, 401, 258, 16);
		cardForm.add(lblCondicoesDeUtilizacao);
		JScrollPane spCondicoesDeUtilizacao = new JScrollPane();
		spCondicoesDeUtilizacao.setBorder(new LineBorder(new Color(214, 220, 229), 1, true));
		spCondicoesDeUtilizacao.setBounds(16, 418, 258, 80);
		cardForm.add(spCondicoesDeUtilizacao);
		txaCondicoesDeUtilizacao = new JTextArea();
		txaCondicoesDeUtilizacao.setName("Condições de utilização");
		txaCondicoesDeUtilizacao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		txaCondicoesDeUtilizacao.setLineWrap(true);
		txaCondicoesDeUtilizacao.setWrapStyleWord(true);
		spCondicoesDeUtilizacao.setViewportView(txaCondicoesDeUtilizacao);

		btnSalvarPlano = new BotaoArredondado("Salvar plano");
		btnSalvarPlano.setBackground(new Color(0, 120, 215));
		btnSalvarPlano.setBounds(16, 528, 258, 36);
		cardForm.add(btnSalvarPlano);

		btnNovoPlano = new BotaoArredondado("Novo plano");
		btnNovoPlano.setBackground(new Color(100, 116, 139));
		btnNovoPlano.setBounds(16, 570, 258, 36);
		cardForm.add(btnNovoPlano);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, null, -1);
		ctrl.campoLeitura(txtCodigo, 0);
		ctrl.campo(txtNome, 1);
		ctrl.campo(txtValorR, 3);
		ctrl.campo(txtValidadeDias, 4);
		ctrl.campo(txaDescricao, 2);
		ctrl.campo(txaCondicoesDeUtilizacao, 5);
		ctrl.botaoSalvar(btnSalvarPlano);
		ctrl.botaoNovo(btnNovoPlano);
		ctrl.regra(Regras.numeros(3, 4));
	}
}
