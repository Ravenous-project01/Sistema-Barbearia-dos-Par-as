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

/** Minha agenda. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlAgenda extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private CampoTexto txtCliente;
	private CampoTexto txtServico;
	private CampoTexto txtData;
	private CampoTexto txtHorario;
	private CampoTexto txtDuracaoMin;
	private CampoTexto txtSituacao;

	public PnlAgenda() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Minha agenda");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Agendamentos sob sua responsabilidade. Selecione um para ver os dados do atendimento.");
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
				{"1", "05/11/2026", "14:00", "João Pedro Almeida", "Corte masculino", "40", "Confirmado"},
				{"2", "05/11/2026", "15:00", "Carlos Eduardo Reis", "Corte + Barba", "60", "Solicitado"},
				{"6", "06/10/2026", "15:00", "João Pedro Almeida", "Corte masculino", "40", "Concluído"},
				{"8", "19/10/2026", "09:00", "Lucas Mendes", "Sobrancelha", "15", "Cancelado"},
			},
			new String[] {"ID", "Data", "Horário", "Cliente", "Serviço", "Duração (min)", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(95);
		table.getColumnModel().getColumn(2).setPreferredWidth(82);
		table.getColumnModel().getColumn(3).setPreferredWidth(158);
		table.getColumnModel().getColumn(4).setPreferredWidth(130);
		table.getColumnModel().getColumn(5).setPreferredWidth(133);
		table.getColumnModel().getColumn(6).setPreferredWidth(106);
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

		JLabel lblServico = new JLabel("Serviço");
		lblServico.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblServico.setForeground(new Color(100, 116, 139));
		lblServico.setBounds(16, 108, 258, 16);
		cardForm.add(lblServico);
		txtServico = new CampoTexto();
		txtServico.setName("Serviço");
		txtServico.setEditable(false);
		txtServico.setBackground(new Color(240, 243, 247));
		txtServico.setBounds(16, 125, 258, 30);
		cardForm.add(txtServico);

		JLabel lblData = new JLabel("Data");
		lblData.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblData.setForeground(new Color(100, 116, 139));
		lblData.setBounds(16, 170, 258, 16);
		cardForm.add(lblData);
		txtData = new CampoTexto();
		txtData.setName("Data");
		txtData.setEditable(false);
		txtData.setBackground(new Color(240, 243, 247));
		txtData.setBounds(16, 187, 258, 30);
		cardForm.add(txtData);

		JLabel lblHorario = new JLabel("Horário");
		lblHorario.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblHorario.setForeground(new Color(100, 116, 139));
		lblHorario.setBounds(16, 232, 258, 16);
		cardForm.add(lblHorario);
		txtHorario = new CampoTexto();
		txtHorario.setName("Horário");
		txtHorario.setEditable(false);
		txtHorario.setBackground(new Color(240, 243, 247));
		txtHorario.setBounds(16, 249, 258, 30);
		cardForm.add(txtHorario);

		JLabel lblDuracaoMin = new JLabel("Duração (min)");
		lblDuracaoMin.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDuracaoMin.setForeground(new Color(100, 116, 139));
		lblDuracaoMin.setBounds(16, 294, 258, 16);
		cardForm.add(lblDuracaoMin);
		txtDuracaoMin = new CampoTexto();
		txtDuracaoMin.setName("Duração (min)");
		txtDuracaoMin.setEditable(false);
		txtDuracaoMin.setBackground(new Color(240, 243, 247));
		txtDuracaoMin.setBounds(16, 311, 258, 30);
		cardForm.add(txtDuracaoMin);

		JLabel lblSituacao = new JLabel("Situação");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(100, 116, 139));
		lblSituacao.setBounds(16, 356, 258, 16);
		cardForm.add(lblSituacao);
		txtSituacao = new CampoTexto();
		txtSituacao.setName("Situação");
		txtSituacao.setEditable(false);
		txtSituacao.setBackground(new Color(240, 243, 247));
		txtSituacao.setBounds(16, 373, 258, 30);
		cardForm.add(txtSituacao);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.somenteLeitura();
		ctrl.busca(txtBusca, cmbFiltro, 6);
		ctrl.campoLeitura(txtCliente, 3);
		ctrl.campoLeitura(txtServico, 4);
		ctrl.campoLeitura(txtData, 1);
		ctrl.campoLeitura(txtHorario, 2);
		ctrl.campoLeitura(txtDuracaoMin, 5);
		ctrl.campoLeitura(txtSituacao, 6);
	}
}
