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

/** Assinaturas. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlAssinaturas extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private CampoTexto txtCodigo;
	private JComboBox<String> cmbCliente;
	private JComboBox<String> cmbPlano;
	private CampoTexto txtDataDeInicio;
	private CampoTexto txtDataDeTermino;
	private JComboBox<String> cmbSituacao;
	private BotaoArredondado btnSalvarAssinatura;
	private BotaoArredondado btnNovaAssinatura;
	private BotaoArredondado btnCancelarAssinatura;

	public PnlAssinaturas() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Assinaturas");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Registre a assinatura de um cliente a um plano e acompanhe a vigência.");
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
		cmbFiltro.setModel(new DefaultComboBoxModel<String>(new String[] {"Todos", "Ativa", "Vencida", "Cancelada"}));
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
				{"1", "João Pedro Almeida", "Plano Premium", "15/10/2026", "14/11/2026", "Ativa"},
				{"2", "Carlos Eduardo Reis", "Plano Básico", "01/09/2026", "01/10/2026", "Vencida"},
				{"3", "Lucas Mendes", "Plano Trimestral", "20/09/2026", "19/12/2026", "Ativa"},
				{"4", "Pedro Henrique Lima", "Plano Básico", "10/10/2026", "09/11/2026", "Ativa"},
				{"5", "André Souza", "Plano Premium", "01/08/2026", "31/08/2026", "Cancelada"},
			},
			new String[] {"ID", "Cliente", "Plano", "Início", "Término", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(158);
		table.getColumnModel().getColumn(2).setPreferredWidth(137);
		table.getColumnModel().getColumn(3).setPreferredWidth(95);
		table.getColumnModel().getColumn(4).setPreferredWidth(95);
		table.getColumnModel().getColumn(5).setPreferredWidth(97);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 620, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 86, 290, 650);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Assinatura");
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

		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCliente.setForeground(new Color(100, 116, 139));
		lblCliente.setBounds(16, 108, 258, 16);
		cardForm.add(lblCliente);
		cmbCliente = new JComboBox<String>();
		cmbCliente.setName("Cliente");
		cmbCliente.setModel(new DefaultComboBoxModel<String>(new String[] {"João Pedro Almeida", "Carlos Eduardo Reis", "Lucas Mendes", "Pedro Henrique Lima"}));
		cmbCliente.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbCliente.setBackground(Color.WHITE);
		cmbCliente.setBounds(16, 125, 258, 30);
		cardForm.add(cmbCliente);

		JLabel lblPlano = new JLabel("Plano");
		lblPlano.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblPlano.setForeground(new Color(100, 116, 139));
		lblPlano.setBounds(16, 170, 258, 16);
		cardForm.add(lblPlano);
		cmbPlano = new JComboBox<String>();
		cmbPlano.setName("Plano");
		cmbPlano.setModel(new DefaultComboBoxModel<String>(new String[] {"Plano Básico", "Plano Premium", "Plano Trimestral"}));
		cmbPlano.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbPlano.setBackground(Color.WHITE);
		cmbPlano.setBounds(16, 187, 258, 30);
		cardForm.add(cmbPlano);

		JLabel lblDataDeInicio = new JLabel("Data de início");
		lblDataDeInicio.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDataDeInicio.setForeground(new Color(100, 116, 139));
		lblDataDeInicio.setBounds(16, 232, 258, 16);
		cardForm.add(lblDataDeInicio);
		txtDataDeInicio = new CampoTexto();
		txtDataDeInicio.setName("Data de início");
		txtDataDeInicio.setDica("dd/mm/aaaa");
		txtDataDeInicio.setBounds(16, 249, 258, 30);
		cardForm.add(txtDataDeInicio);

		JLabel lblDataDeTermino = new JLabel("Data de término");
		lblDataDeTermino.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDataDeTermino.setForeground(new Color(100, 116, 139));
		lblDataDeTermino.setBounds(16, 294, 258, 16);
		cardForm.add(lblDataDeTermino);
		txtDataDeTermino = new CampoTexto();
		txtDataDeTermino.setName("Data de término");
		txtDataDeTermino.setDica("dd/mm/aaaa");
		txtDataDeTermino.setBounds(16, 311, 258, 30);
		cardForm.add(txtDataDeTermino);

		JLabel lblSituacao = new JLabel("Situação");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(100, 116, 139));
		lblSituacao.setBounds(16, 356, 258, 16);
		cardForm.add(lblSituacao);
		cmbSituacao = new JComboBox<String>();
		cmbSituacao.setName("Situação");
		cmbSituacao.setModel(new DefaultComboBoxModel<String>(new String[] {"Ativa", "Vencida", "Cancelada"}));
		cmbSituacao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbSituacao.setBackground(Color.WHITE);
		cmbSituacao.setBounds(16, 373, 258, 30);
		cardForm.add(cmbSituacao);

		btnSalvarAssinatura = new BotaoArredondado("Salvar assinatura");
		btnSalvarAssinatura.setBackground(new Color(0, 120, 215));
		btnSalvarAssinatura.setBounds(16, 516, 258, 36);
		cardForm.add(btnSalvarAssinatura);

		btnNovaAssinatura = new BotaoArredondado("Nova assinatura");
		btnNovaAssinatura.setBackground(new Color(100, 116, 139));
		btnNovaAssinatura.setBounds(16, 558, 258, 36);
		cardForm.add(btnNovaAssinatura);

		btnCancelarAssinatura = new BotaoArredondado("Cancelar assinatura");
		btnCancelarAssinatura.setBackground(new Color(185, 28, 28));
		btnCancelarAssinatura.setBounds(16, 600, 258, 36);
		cardForm.add(btnCancelarAssinatura);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, cmbFiltro, 5);
		ctrl.campoLeitura(txtCodigo, 0);
		ctrl.campo(cmbCliente, 1);
		ctrl.campo(cmbPlano, 2);
		ctrl.campo(txtDataDeInicio, 3);
		ctrl.campo(txtDataDeTermino, 4);
		ctrl.campo(cmbSituacao, 5);
		ctrl.botaoSalvar(btnSalvarAssinatura);
		ctrl.botaoNovo(btnNovaAssinatura);
		ctrl.acao(btnCancelarAssinatura, 5, "Cancelada", "Ativa", "Vencida");
		ctrl.regra(Regras.todas(Regras.datas(3, 4), Regras.periodo(3, 4)));
	}
}
