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

/** Agendamentos. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlAgendamentos extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private CampoTexto txtCodigo;
	private JComboBox<String> cmbCliente;
	private JComboBox<String> cmbBarbeiro;
	private JComboBox<String> cmbServico;
	private CampoTexto txtData;
	private CampoTexto txtHorario;
	private JComboBox<String> cmbSituacao;
	private BotaoArredondado btnSalvarAgendamento;
	private BotaoArredondado btnNovoAgendamento;
	private BotaoArredondado btnConfirmar;
	private BotaoArredondado btnCancelarAgendamento;

	public PnlAgendamentos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Agendamentos");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Gerencie os horários. O sistema bloqueia conflitos do mesmo barbeiro.");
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
		cmbFiltro.setModel(new DefaultComboBoxModel<String>(new String[] {"Todos", "Solicitado", "Confirmado", "Concluído", "Cancelado"}));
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
				{"1", "João Pedro Almeida", "Rafael Lima", "Corte masculino", "05/11/2026", "14:00", "40", "Confirmado"},
				{"2", "Carlos Eduardo Reis", "Rafael Lima", "Corte + Barba", "05/11/2026", "15:00", "60", "Solicitado"},
				{"3", "Lucas Mendes", "Bruno Costa", "Barba", "05/11/2026", "10:00", "30", "Confirmado"},
				{"4", "Pedro Henrique Lima", "Diego Santos", "Corte masculino", "04/11/2026", "16:00", "40", "Confirmado"},
				{"5", "João Pedro Almeida", "Bruno Costa", "Barba", "20/10/2026", "11:00", "30", "Concluído"},
				{"6", "João Pedro Almeida", "Rafael Lima", "Corte masculino", "06/10/2026", "15:00", "40", "Concluído"},
				{"7", "Carlos Eduardo Reis", "Diego Santos", "Corte masculino", "03/11/2026", "09:30", "40", "Confirmado"},
				{"8", "Lucas Mendes", "Rafael Lima", "Sobrancelha", "19/10/2026", "09:00", "15", "Cancelado"},
				{"9", "Pedro Henrique Lima", "Bruno Costa", "Corte + Barba", "03/11/2026", "15:00", "60", "Confirmado"},
			},
			new String[] {"ID", "Cliente", "Barbeiro", "Serviço", "Data", "Horário", "Duração (min)", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(158);
		table.getColumnModel().getColumn(2).setPreferredWidth(109);
		table.getColumnModel().getColumn(3).setPreferredWidth(130);
		table.getColumnModel().getColumn(4).setPreferredWidth(95);
		table.getColumnModel().getColumn(5).setPreferredWidth(82);
		table.getColumnModel().getColumn(6).setMinWidth(0);
		table.getColumnModel().getColumn(6).setPreferredWidth(0);
		table.getColumnModel().getColumn(6).setMaxWidth(0);
		table.getColumnModel().getColumn(7).setPreferredWidth(106);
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

		JLabel lblFormTitulo = new JLabel("Agendamento");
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
		lblCliente.setBounds(16, 105, 258, 16);
		cardForm.add(lblCliente);
		cmbCliente = new JComboBox<String>();
		cmbCliente.setName("Cliente");
		cmbCliente.setModel(new DefaultComboBoxModel<String>(new String[] {"João Pedro Almeida", "Carlos Eduardo Reis", "Lucas Mendes", "Pedro Henrique Lima"}));
		cmbCliente.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbCliente.setBackground(Color.WHITE);
		cmbCliente.setBounds(16, 122, 258, 30);
		cardForm.add(cmbCliente);

		JLabel lblBarbeiro = new JLabel("Barbeiro");
		lblBarbeiro.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblBarbeiro.setForeground(new Color(100, 116, 139));
		lblBarbeiro.setBounds(16, 164, 258, 16);
		cardForm.add(lblBarbeiro);
		cmbBarbeiro = new JComboBox<String>();
		cmbBarbeiro.setName("Barbeiro");
		cmbBarbeiro.setModel(new DefaultComboBoxModel<String>(new String[] {"Rafael Lima", "Bruno Costa", "Diego Santos"}));
		cmbBarbeiro.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbBarbeiro.setBackground(Color.WHITE);
		cmbBarbeiro.setBounds(16, 181, 258, 30);
		cardForm.add(cmbBarbeiro);

		JLabel lblServico = new JLabel("Serviço");
		lblServico.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblServico.setForeground(new Color(100, 116, 139));
		lblServico.setBounds(16, 223, 258, 16);
		cardForm.add(lblServico);
		cmbServico = new JComboBox<String>();
		cmbServico.setName("Serviço");
		cmbServico.setModel(new DefaultComboBoxModel<String>(new String[] {"Corte masculino", "Barba", "Corte + Barba", "Sobrancelha", "Pigmentação", "Hidratação capilar"}));
		cmbServico.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbServico.setBackground(Color.WHITE);
		cmbServico.setBounds(16, 240, 258, 30);
		cardForm.add(cmbServico);

		JLabel lblData = new JLabel("Data");
		lblData.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblData.setForeground(new Color(100, 116, 139));
		lblData.setBounds(16, 282, 258, 16);
		cardForm.add(lblData);
		txtData = new CampoTexto();
		txtData.setName("Data");
		txtData.setDica("dd/mm/aaaa");
		txtData.setBounds(16, 299, 258, 30);
		cardForm.add(txtData);

		JLabel lblHorario = new JLabel("Horário");
		lblHorario.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblHorario.setForeground(new Color(100, 116, 139));
		lblHorario.setBounds(16, 341, 258, 16);
		cardForm.add(lblHorario);
		txtHorario = new CampoTexto();
		txtHorario.setName("Horário");
		txtHorario.setDica("hh:mm");
		txtHorario.setBounds(16, 358, 258, 30);
		cardForm.add(txtHorario);

		JLabel lblSituacao = new JLabel("Situação");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(100, 116, 139));
		lblSituacao.setBounds(16, 400, 258, 16);
		cardForm.add(lblSituacao);
		cmbSituacao = new JComboBox<String>();
		cmbSituacao.setName("Situação");
		cmbSituacao.setModel(new DefaultComboBoxModel<String>(new String[] {"Solicitado", "Confirmado", "Concluído", "Cancelado"}));
		cmbSituacao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbSituacao.setBackground(Color.WHITE);
		cmbSituacao.setBounds(16, 417, 258, 30);
		cardForm.add(cmbSituacao);

		btnSalvarAgendamento = new BotaoArredondado("Salvar agendamento");
		btnSalvarAgendamento.setBackground(new Color(0, 120, 215));
		btnSalvarAgendamento.setBounds(16, 474, 258, 36);
		cardForm.add(btnSalvarAgendamento);

		btnNovoAgendamento = new BotaoArredondado("Novo agendamento");
		btnNovoAgendamento.setBackground(new Color(100, 116, 139));
		btnNovoAgendamento.setBounds(16, 516, 258, 36);
		cardForm.add(btnNovoAgendamento);

		btnConfirmar = new BotaoArredondado("Confirmar");
		btnConfirmar.setBackground(new Color(22, 128, 61));
		btnConfirmar.setBounds(16, 558, 258, 36);
		cardForm.add(btnConfirmar);

		btnCancelarAgendamento = new BotaoArredondado("Cancelar agendamento");
		btnCancelarAgendamento.setBackground(new Color(185, 28, 28));
		btnCancelarAgendamento.setBounds(16, 600, 258, 36);
		cardForm.add(btnCancelarAgendamento);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.modeloCompartilhado(DadosExemplo.AGENDAMENTOS);
		ctrl.busca(txtBusca, cmbFiltro, 7);
		ctrl.campoLeitura(txtCodigo, 0);
		ctrl.campo(cmbCliente, 1);
		ctrl.campo(cmbBarbeiro, 2);
		ctrl.campo(cmbServico, 3);
		ctrl.campo(txtData, 4);
		ctrl.campo(txtHorario, 5);
		ctrl.campo(cmbSituacao, 7);
		ctrl.botaoSalvar(btnSalvarAgendamento);
		ctrl.botaoNovo(btnNovoAgendamento);
		ctrl.acao(btnConfirmar, 7, "Confirmado", "Solicitado");
		ctrl.acao(btnCancelarAgendamento, 7, "Cancelado", "Solicitado", "Confirmado");
		ctrl.regra(Regras.agendamento(1, 2, 3, 4, 5, 6, null));
	}
}
