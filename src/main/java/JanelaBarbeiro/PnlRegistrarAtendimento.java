package JanelaBarbeiro;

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

/** Registrar atendimento. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlRegistrarAtendimento extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private CampoTexto txtCodigo;
	private JComboBox<String> cmbAgendamento;
	private CampoTexto txtDataDeRealizacao;
	private JComboBox<String> cmbSituacao;
	private JTextArea txaObservacoes;
	private BotaoArredondado btnRegistrarAtendimento;
	private BotaoArredondado btnNovoAtendimento;

	public PnlRegistrarAtendimento() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Registrar atendimento");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Informe a data, a situação e as observações do serviço executado.");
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
				{"1", "#6", "João Pedro Almeida", "Corte masculino", "06/10/2026", "Realizado", "Degradê baixo, máquina 1 nas laterais"},
				{"4", "#8", "Lucas Mendes", "Sobrancelha", "19/10/2026", "Não compareceu", "Cancelado pelo cliente em cima da hora"},
			},
			new String[] {"ID", "Agendamento", "Cliente", "Serviço", "Realização", "Situação", "Observações"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(116);
		table.getColumnModel().getColumn(2).setPreferredWidth(151);
		table.getColumnModel().getColumn(3).setPreferredWidth(130);
		table.getColumnModel().getColumn(4).setPreferredWidth(108);
		table.getColumnModel().getColumn(5).setPreferredWidth(138);
		table.getColumnModel().getColumn(6).setMinWidth(0);
		table.getColumnModel().getColumn(6).setPreferredWidth(0);
		table.getColumnModel().getColumn(6).setMaxWidth(0);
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

		JLabel lblFormTitulo = new JLabel("Atendimento");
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

		JLabel lblAgendamento = new JLabel("Agendamento");
		lblAgendamento.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblAgendamento.setForeground(new Color(100, 116, 139));
		lblAgendamento.setBounds(16, 108, 258, 16);
		cardForm.add(lblAgendamento);
		cmbAgendamento = new JComboBox<String>();
		cmbAgendamento.setName("Agendamento");
		cmbAgendamento.setModel(new DefaultComboBoxModel<String>(new String[] {"#1", "#2", "#6", "#8"}));
		cmbAgendamento.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbAgendamento.setBackground(Color.WHITE);
		cmbAgendamento.setBounds(16, 125, 258, 30);
		cardForm.add(cmbAgendamento);

		JLabel lblDataDeRealizacao = new JLabel("Data de realização");
		lblDataDeRealizacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDataDeRealizacao.setForeground(new Color(100, 116, 139));
		lblDataDeRealizacao.setBounds(16, 170, 258, 16);
		cardForm.add(lblDataDeRealizacao);
		txtDataDeRealizacao = new CampoTexto();
		txtDataDeRealizacao.setName("Data de realização");
		txtDataDeRealizacao.setDica("dd/mm/aaaa");
		txtDataDeRealizacao.setBounds(16, 187, 258, 30);
		cardForm.add(txtDataDeRealizacao);

		JLabel lblSituacao = new JLabel("Situação");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(100, 116, 139));
		lblSituacao.setBounds(16, 232, 258, 16);
		cardForm.add(lblSituacao);
		cmbSituacao = new JComboBox<String>();
		cmbSituacao.setName("Situação");
		cmbSituacao.setModel(new DefaultComboBoxModel<String>(new String[] {"Realizado", "Em andamento", "Não compareceu"}));
		cmbSituacao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbSituacao.setBackground(Color.WHITE);
		cmbSituacao.setBounds(16, 249, 258, 30);
		cardForm.add(cmbSituacao);

		JLabel lblObservacoes = new JLabel("Observações");
		lblObservacoes.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblObservacoes.setForeground(new Color(100, 116, 139));
		lblObservacoes.setBounds(16, 294, 258, 16);
		cardForm.add(lblObservacoes);
		JScrollPane spObservacoes = new JScrollPane();
		spObservacoes.setBorder(new LineBorder(new Color(214, 220, 229), 1, true));
		spObservacoes.setBounds(16, 311, 258, 80);
		cardForm.add(spObservacoes);
		txaObservacoes = new JTextArea();
		txaObservacoes.setName("Observações");
		txaObservacoes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		txaObservacoes.setLineWrap(true);
		txaObservacoes.setWrapStyleWord(true);
		spObservacoes.setViewportView(txaObservacoes);

		btnRegistrarAtendimento = new BotaoArredondado("Registrar atendimento");
		btnRegistrarAtendimento.setBackground(new Color(0, 120, 215));
		btnRegistrarAtendimento.setBounds(16, 558, 258, 36);
		cardForm.add(btnRegistrarAtendimento);

		btnNovoAtendimento = new BotaoArredondado("Novo atendimento");
		btnNovoAtendimento.setBackground(new Color(100, 116, 139));
		btnNovoAtendimento.setBounds(16, 600, 258, 36);
		cardForm.add(btnNovoAtendimento);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, cmbFiltro, 5);
		ctrl.campoLeitura(txtCodigo, 0);
		ctrl.campo(cmbAgendamento, 1);
		ctrl.campo(txtDataDeRealizacao, 4);
		ctrl.campo(cmbSituacao, 5);
		ctrl.campo(txaObservacoes, 6);
		ctrl.botaoSalvar(btnRegistrarAtendimento);
		ctrl.botaoNovo(btnNovoAtendimento);
		ctrl.regra(Regras.todas(Regras.datas(4), Regras.atendimentoVinculado(1, 2, 3, 5)));
	}
}
