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

/** Barbeiros. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlBarbeiros extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private CampoTexto txtCodigo;
	private CampoTexto txtNome;
	private CampoTexto txtTelefone;
	private CampoTexto txtEspecialidade;
	private JComboBox<String> cmbSituacaoProfissional;
	private BotaoArredondado btnSalvarBarbeiro;
	private BotaoArredondado btnNovoBarbeiro;
	private BotaoArredondado btnDesativar;
	private BotaoArredondado btnReativar;

	public PnlBarbeiros() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Barbeiros");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Cadastre, atualize e desative profissionais.");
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
				{"1", "Rafael Lima", "(81) 98888-0001", "Degradê e corte moderno", "Ativo"},
				{"2", "Bruno Costa", "(81) 98888-0002", "Barba e navalha", "Ativo"},
				{"3", "Diego Santos", "(81) 98888-0003", "Corte clássico e química", "Ativo"},
				{"4", "Tiago Nunes", "(81) 98888-0004", "Pigmentação", "Inativo"},
			},
			new String[] {"ID", "Nome", "Telefone", "Especialidade", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(109);
		table.getColumnModel().getColumn(2).setPreferredWidth(130);
		table.getColumnModel().getColumn(3).setPreferredWidth(194);
		table.getColumnModel().getColumn(4).setPreferredWidth(90);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 620, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 86, 290, 650);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Barbeiro");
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
		lblNome.setBounds(16, 108, 258, 16);
		cardForm.add(lblNome);
		txtNome = new CampoTexto();
		txtNome.setName("Nome");
		txtNome.setDica("Nome completo");
		txtNome.setBounds(16, 125, 258, 30);
		cardForm.add(txtNome);

		JLabel lblTelefone = new JLabel("Telefone");
		lblTelefone.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblTelefone.setForeground(new Color(100, 116, 139));
		lblTelefone.setBounds(16, 170, 258, 16);
		cardForm.add(lblTelefone);
		txtTelefone = new CampoTexto();
		txtTelefone.setName("Telefone");
		txtTelefone.setDica("(00) 00000-0000");
		txtTelefone.setBounds(16, 187, 258, 30);
		cardForm.add(txtTelefone);

		JLabel lblEspecialidade = new JLabel("Especialidade");
		lblEspecialidade.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblEspecialidade.setForeground(new Color(100, 116, 139));
		lblEspecialidade.setBounds(16, 232, 258, 16);
		cardForm.add(lblEspecialidade);
		txtEspecialidade = new CampoTexto();
		txtEspecialidade.setName("Especialidade");
		txtEspecialidade.setDica("Ex.: barba e navalha");
		txtEspecialidade.setBounds(16, 249, 258, 30);
		cardForm.add(txtEspecialidade);

		JLabel lblSituacaoProfissional = new JLabel("Situação profissional");
		lblSituacaoProfissional.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacaoProfissional.setForeground(new Color(100, 116, 139));
		lblSituacaoProfissional.setBounds(16, 294, 258, 16);
		cardForm.add(lblSituacaoProfissional);
		cmbSituacaoProfissional = new JComboBox<String>();
		cmbSituacaoProfissional.setName("Situação profissional");
		cmbSituacaoProfissional.setModel(new DefaultComboBoxModel<String>(new String[] {"Ativo", "Inativo"}));
		cmbSituacaoProfissional.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbSituacaoProfissional.setBackground(Color.WHITE);
		cmbSituacaoProfissional.setBounds(16, 311, 258, 30);
		cardForm.add(cmbSituacaoProfissional);

		btnSalvarBarbeiro = new BotaoArredondado("Salvar barbeiro");
		btnSalvarBarbeiro.setBackground(new Color(0, 120, 215));
		btnSalvarBarbeiro.setBounds(16, 474, 258, 36);
		cardForm.add(btnSalvarBarbeiro);

		btnNovoBarbeiro = new BotaoArredondado("Novo barbeiro");
		btnNovoBarbeiro.setBackground(new Color(100, 116, 139));
		btnNovoBarbeiro.setBounds(16, 516, 258, 36);
		cardForm.add(btnNovoBarbeiro);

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
		ctrl.busca(txtBusca, cmbFiltro, 4);
		ctrl.campoLeitura(txtCodigo, 0);
		ctrl.campo(txtNome, 1);
		ctrl.campo(txtTelefone, 2);
		ctrl.campo(txtEspecialidade, 3);
		ctrl.campo(cmbSituacaoProfissional, 4);
		ctrl.botaoSalvar(btnSalvarBarbeiro);
		ctrl.botaoNovo(btnNovoBarbeiro);
		ctrl.acao(btnDesativar, 4, "Inativo", "Ativo");
		ctrl.acao(btnReativar, 4, "Ativo", "Inativo");
	}
}
