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

/** Clientes. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlClientes extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private CampoTexto txtCodigo;
	private CampoTexto txtNome;
	private CampoTexto txtCPF;
	private CampoTexto txtTelefone;
	private CampoTexto txtEMail;
	private CampoTexto txtDataDeCadastro;
	private JComboBox<String> cmbSituacao;
	private BotaoArredondado btnSalvarCliente;
	private BotaoArredondado btnNovoCliente;
	private BotaoArredondado btnDesativar;
	private BotaoArredondado btnReativar;

	public PnlClientes() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Clientes");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Cadastre, atualize e desative clientes.");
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
		cmbFiltro.setModel(new DefaultComboBoxModel<String>(new String[] {"Todos", "Ativo", "Inativo"}));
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
				{"1", "João Pedro Almeida", "111.222.333-44", "(81) 99111-0001", "joao.pedro@email.com", "10/08/2026", "Ativo"},
				{"2", "Carlos Eduardo Reis", "222.333.444-55", "(81) 99111-0002", "carlos.reis@email.com", "22/08/2026", "Ativo"},
				{"3", "Lucas Mendes", "333.444.555-66", "(81) 99111-0003", "lucas.mendes@email.com", "05/09/2026", "Ativo"},
				{"4", "André Souza", "444.555.666-77", "(81) 99111-0004", "andre.souza@email.com", "01/07/2026", "Inativo"},
				{"5", "Pedro Henrique Lima", "555.666.777-88", "(81) 99111-0005", "pedro.lima@email.com", "30/09/2026", "Ativo"},
			},
			new String[] {"ID", "Nome", "CPF", "Telefone", "E-mail", "Cadastro", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(158);
		table.getColumnModel().getColumn(2).setPreferredWidth(123);
		table.getColumnModel().getColumn(3).setPreferredWidth(130);
		table.getColumnModel().getColumn(4).setPreferredWidth(180);
		table.getColumnModel().getColumn(5).setPreferredWidth(95);
		table.getColumnModel().getColumn(6).setPreferredWidth(90);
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

		JLabel lblFormTitulo = new JLabel("Cliente");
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
		lblNome.setBounds(16, 105, 258, 16);
		cardForm.add(lblNome);
		txtNome = new CampoTexto();
		txtNome.setName("Nome");
		txtNome.setDica("Nome completo");
		txtNome.setBounds(16, 122, 258, 30);
		cardForm.add(txtNome);

		JLabel lblCPF = new JLabel("CPF");
		lblCPF.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCPF.setForeground(new Color(100, 116, 139));
		lblCPF.setBounds(16, 164, 258, 16);
		cardForm.add(lblCPF);
		txtCPF = new CampoTexto();
		txtCPF.setName("CPF");
		txtCPF.setDica("000.000.000-00");
		txtCPF.setBounds(16, 181, 258, 30);
		cardForm.add(txtCPF);

		JLabel lblTelefone = new JLabel("Telefone");
		lblTelefone.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblTelefone.setForeground(new Color(100, 116, 139));
		lblTelefone.setBounds(16, 223, 258, 16);
		cardForm.add(lblTelefone);
		txtTelefone = new CampoTexto();
		txtTelefone.setName("Telefone");
		txtTelefone.setDica("(00) 00000-0000");
		txtTelefone.setBounds(16, 240, 258, 30);
		cardForm.add(txtTelefone);

		JLabel lblEMail = new JLabel("E-mail");
		lblEMail.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblEMail.setForeground(new Color(100, 116, 139));
		lblEMail.setBounds(16, 282, 258, 16);
		cardForm.add(lblEMail);
		txtEMail = new CampoTexto();
		txtEMail.setName("E-mail");
		txtEMail.setDica("nome@email.com");
		txtEMail.setBounds(16, 299, 258, 30);
		cardForm.add(txtEMail);

		JLabel lblDataDeCadastro = new JLabel("Data de cadastro");
		lblDataDeCadastro.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDataDeCadastro.setForeground(new Color(100, 116, 139));
		lblDataDeCadastro.setBounds(16, 341, 258, 16);
		cardForm.add(lblDataDeCadastro);
		txtDataDeCadastro = new CampoTexto();
		txtDataDeCadastro.setName("Data de cadastro");
		txtDataDeCadastro.setEditable(false);
		txtDataDeCadastro.setBackground(new Color(240, 243, 247));
		txtDataDeCadastro.setBounds(16, 358, 258, 30);
		cardForm.add(txtDataDeCadastro);

		JLabel lblSituacao = new JLabel("Situação");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(100, 116, 139));
		lblSituacao.setBounds(16, 400, 258, 16);
		cardForm.add(lblSituacao);
		cmbSituacao = new JComboBox<String>();
		cmbSituacao.setName("Situação");
		cmbSituacao.setModel(new DefaultComboBoxModel<String>(new String[] {"Ativo", "Inativo"}));
		cmbSituacao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbSituacao.setBackground(Color.WHITE);
		cmbSituacao.setBounds(16, 417, 258, 30);
		cardForm.add(cmbSituacao);

		btnSalvarCliente = new BotaoArredondado("Salvar cliente");
		btnSalvarCliente.setBackground(new Color(0, 120, 215));
		btnSalvarCliente.setBounds(16, 474, 258, 36);
		cardForm.add(btnSalvarCliente);

		btnNovoCliente = new BotaoArredondado("Novo cliente");
		btnNovoCliente.setBackground(new Color(100, 116, 139));
		btnNovoCliente.setBounds(16, 516, 258, 36);
		cardForm.add(btnNovoCliente);

		btnDesativar = new BotaoArredondado("Desativar");
		btnDesativar.setBackground(new Color(185, 28, 28));
		btnDesativar.setBounds(16, 558, 258, 36);
		cardForm.add(btnDesativar);

		btnReativar = new BotaoArredondado("Reativar");
		btnReativar.setBackground(new Color(22, 128, 61));
		btnReativar.setBounds(16, 600, 258, 36);
		cardForm.add(btnReativar);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, cmbFiltro, 6);
		ctrl.campoLeitura(txtCodigo, 0);
		ctrl.campo(txtNome, 1);
		ctrl.campo(txtCPF, 2);
		ctrl.campo(txtTelefone, 3);
		ctrl.campo(txtEMail, 4);
		ctrl.campoLeitura(txtDataDeCadastro, 5);
		ctrl.campo(cmbSituacao, 6);
		ctrl.botaoSalvar(btnSalvarCliente);
		ctrl.botaoNovo(btnNovoCliente);
		ctrl.acao(btnDesativar, 6, "Inativo", "Ativo");
		ctrl.acao(btnReativar, 6, "Ativo", "Inativo");
		ctrl.padrao(5, DadosExemplo.HOJE);
	}
}
