package JanelaCliente;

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

/** Meus agendamentos. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlAgendamentos extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private JComboBox<String> cmbServico;
	private JComboBox<String> cmbBarbeiro;
	private CampoTexto txtData;
	private CampoTexto txtHorario;
	private BotaoArredondado btnSolicitarAgendamento;
	private BotaoArredondado btnNovo;
	private BotaoArredondado btnCancelarAgendamento;

	public PnlAgendamentos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Meus agendamentos");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Solicite um horário ou cancele um agendamento existente.");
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
				{"1", "Corte masculino", "Rafael Lima", "05/11/2026", "14:00", "40", "Confirmado"},
				{"5", "Barba", "Bruno Costa", "20/10/2026", "11:00", "30", "Concluído"},
				{"6", "Corte masculino", "Rafael Lima", "06/10/2026", "15:00", "40", "Concluído"},
			},
			new String[] {"ID", "Serviço", "Barbeiro", "Data", "Horário", "Duração (min)", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(130);
		table.getColumnModel().getColumn(2).setPreferredWidth(102);
		table.getColumnModel().getColumn(3).setPreferredWidth(95);
		table.getColumnModel().getColumn(4).setPreferredWidth(82);
		table.getColumnModel().getColumn(5).setMinWidth(0);
		table.getColumnModel().getColumn(5).setPreferredWidth(0);
		table.getColumnModel().getColumn(5).setMaxWidth(0);
		table.getColumnModel().getColumn(6).setPreferredWidth(106);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 620, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 86, 290, 650);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Solicitar agendamento");
		lblFormTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblFormTitulo.setForeground(new Color(30, 41, 59));
		lblFormTitulo.setBounds(16, 12, 250, 22);
		cardForm.add(lblFormTitulo);
		JLabel lblServico = new JLabel("Serviço");
		lblServico.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblServico.setForeground(new Color(100, 116, 139));
		lblServico.setBounds(16, 46, 258, 16);
		cardForm.add(lblServico);
		cmbServico = new JComboBox<String>();
		cmbServico.setName("Serviço");
		cmbServico.setModel(new DefaultComboBoxModel<String>(new String[] {"Corte masculino", "Barba", "Corte + Barba", "Sobrancelha", "Pigmentação", "Hidratação capilar"}));
		cmbServico.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbServico.setBackground(Color.WHITE);
		cmbServico.setBounds(16, 63, 258, 30);
		cardForm.add(cmbServico);

		JLabel lblBarbeiro = new JLabel("Barbeiro");
		lblBarbeiro.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblBarbeiro.setForeground(new Color(100, 116, 139));
		lblBarbeiro.setBounds(16, 108, 258, 16);
		cardForm.add(lblBarbeiro);
		cmbBarbeiro = new JComboBox<String>();
		cmbBarbeiro.setName("Barbeiro");
		cmbBarbeiro.setModel(new DefaultComboBoxModel<String>(new String[] {"Rafael Lima", "Bruno Costa", "Diego Santos"}));
		cmbBarbeiro.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbBarbeiro.setBackground(Color.WHITE);
		cmbBarbeiro.setBounds(16, 125, 258, 30);
		cardForm.add(cmbBarbeiro);

		JLabel lblData = new JLabel("Data");
		lblData.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblData.setForeground(new Color(100, 116, 139));
		lblData.setBounds(16, 170, 258, 16);
		cardForm.add(lblData);
		txtData = new CampoTexto();
		txtData.setName("Data");
		txtData.setDica("dd/mm/aaaa");
		txtData.setBounds(16, 187, 258, 30);
		cardForm.add(txtData);

		JLabel lblHorario = new JLabel("Horário");
		lblHorario.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblHorario.setForeground(new Color(100, 116, 139));
		lblHorario.setBounds(16, 232, 258, 16);
		cardForm.add(lblHorario);
		txtHorario = new CampoTexto();
		txtHorario.setName("Horário");
		txtHorario.setDica("hh:mm");
		txtHorario.setBounds(16, 249, 258, 30);
		cardForm.add(txtHorario);

		btnSolicitarAgendamento = new BotaoArredondado("Solicitar agendamento");
		btnSolicitarAgendamento.setBackground(new Color(0, 120, 215));
		btnSolicitarAgendamento.setBounds(16, 516, 258, 36);
		cardForm.add(btnSolicitarAgendamento);

		btnNovo = new BotaoArredondado("Novo");
		btnNovo.setBackground(new Color(100, 116, 139));
		btnNovo.setBounds(16, 558, 258, 36);
		cardForm.add(btnNovo);

		btnCancelarAgendamento = new BotaoArredondado("Cancelar agendamento");
		btnCancelarAgendamento.setBackground(new Color(185, 28, 28));
		btnCancelarAgendamento.setBounds(16, 600, 258, 36);
		cardForm.add(btnCancelarAgendamento);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, cmbFiltro, 6);
		ctrl.campo(cmbServico, 1);
		ctrl.campo(cmbBarbeiro, 2);
		ctrl.campo(txtData, 3);
		ctrl.campo(txtHorario, 4);
		ctrl.botaoSalvar(btnSolicitarAgendamento);
		ctrl.botaoNovo(btnNovo);
		ctrl.acao(btnCancelarAgendamento, 6, "Cancelado", "Solicitado", "Confirmado");
		ctrl.padrao(6, "Solicitado");
		ctrl.regra(Regras.agendamento(-1, 2, 1, 3, 4, 5, DadosExemplo.CLIENTE_LOGADO));
	}
}
