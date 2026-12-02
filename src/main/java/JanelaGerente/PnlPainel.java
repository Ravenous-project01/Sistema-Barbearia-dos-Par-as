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

/** Painel administrativo do gerente. */
public class PnlPainel extends JPanel {
	private static final long serialVersionUID = 1L;
	private JLabel lblQtdHoje;
	private JLabel lblQtdAtivas;
	private JLabel lblQtdPendentes;
	private JLabel lblQtdAtraso;

	public PnlPainel() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Painel administrativo");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Visão geral da barbearia.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);
		Cartao cardHoje = new Cartao();
		cardHoje.setLayout(null);
		cardHoje.setBounds(26, 86, 240, 86);
		this.add(cardHoje);
		JLabel lbldHojeRotulo = new JLabel("Agendamentos hoje");
		lbldHojeRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lbldHojeRotulo.setForeground(new Color(100, 116, 139));
		lbldHojeRotulo.setBounds(16, 12, 208, 18);
		cardHoje.add(lbldHojeRotulo);
		lblQtdHoje = new JLabel("2");
		lblQtdHoje.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lblQtdHoje.setForeground(new Color(0, 120, 215));
		lblQtdHoje.setBounds(16, 36, 208, 40);
		cardHoje.add(lblQtdHoje);

		Cartao cardAtivas = new Cartao();
		cardAtivas.setLayout(null);
		cardAtivas.setBounds(278, 86, 240, 86);
		this.add(cardAtivas);
		JLabel lbldAtivasRotulo = new JLabel("Assinaturas ativas");
		lbldAtivasRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lbldAtivasRotulo.setForeground(new Color(100, 116, 139));
		lbldAtivasRotulo.setBounds(16, 12, 208, 18);
		cardAtivas.add(lbldAtivasRotulo);
		lblQtdAtivas = new JLabel("3");
		lblQtdAtivas.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lblQtdAtivas.setForeground(new Color(22, 128, 61));
		lblQtdAtivas.setBounds(16, 36, 208, 40);
		cardAtivas.add(lblQtdAtivas);

		Cartao cardPendentes = new Cartao();
		cardPendentes.setLayout(null);
		cardPendentes.setBounds(530, 86, 240, 86);
		this.add(cardPendentes);
		JLabel lbldPendentesRotulo = new JLabel("Pagamentos pendentes");
		lbldPendentesRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lbldPendentesRotulo.setForeground(new Color(100, 116, 139));
		lbldPendentesRotulo.setBounds(16, 12, 208, 18);
		cardPendentes.add(lbldPendentesRotulo);
		lblQtdPendentes = new JLabel("2");
		lblQtdPendentes.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lblQtdPendentes.setForeground(new Color(180, 83, 9));
		lblQtdPendentes.setBounds(16, 36, 208, 40);
		cardPendentes.add(lblQtdPendentes);

		Cartao cardAtraso = new Cartao();
		cardAtraso.setLayout(null);
		cardAtraso.setBounds(782, 86, 240, 86);
		this.add(cardAtraso);
		JLabel lbldAtrasoRotulo = new JLabel("Pagamentos em atraso");
		lbldAtrasoRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lbldAtrasoRotulo.setForeground(new Color(100, 116, 139));
		lbldAtrasoRotulo.setBounds(16, 12, 208, 18);
		cardAtraso.add(lbldAtrasoRotulo);
		lblQtdAtraso = new JLabel("1");
		lblQtdAtraso.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lblQtdAtraso.setForeground(new Color(185, 28, 28));
		lblQtdAtraso.setBounds(16, 36, 208, 40);
		cardAtraso.add(lblQtdAtraso);

		Cartao cardAgenda = new Cartao();
		cardAgenda.setLayout(null);
		cardAgenda.setBounds(26, 186, 996, 270);
		this.add(cardAgenda);
		JLabel lbldAgendaTitulo = new JLabel("Agenda de hoje (03/11/2026)");
		lbldAgendaTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lbldAgendaTitulo.setForeground(new Color(30, 41, 59));
		lbldAgendaTitulo.setBounds(16, 12, 964, 22);
		cardAgenda.add(lbldAgendaTitulo);
		JScrollPane spdAgenda = new JScrollPane();
		spdAgenda.setBorder(new LineBorder(new Color(214, 220, 229)));
		spdAgenda.setBounds(16, 44, 964, 210);
		cardAgenda.add(spdAgenda);

		TabelaPadrao tableAgendaHoje = new TabelaPadrao();
		tableAgendaHoje.setModel(new DefaultTableModel(
			new Object[][] {
				{"09:30", "Carlos Eduardo Reis", "Diego Santos", "Corte masculino", "Confirmado"},
				{"15:00", "Pedro Henrique Lima", "Bruno Costa", "Corte + Barba", "Confirmado"},
			},
			new String[] {"Horário", "Cliente", "Barbeiro", "Serviço", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tableAgendaHoje.getColumnModel().getColumn(0).setPreferredWidth(82);
		tableAgendaHoje.getColumnModel().getColumn(1).setPreferredWidth(158);
		tableAgendaHoje.getColumnModel().getColumn(2).setPreferredWidth(109);
		tableAgendaHoje.getColumnModel().getColumn(3).setPreferredWidth(130);
		tableAgendaHoje.getColumnModel().getColumn(4).setPreferredWidth(106);
		spdAgenda.setViewportView(tableAgendaHoje);

		Cartao cardPendencias = new Cartao();
		cardPendencias.setLayout(null);
		cardPendencias.setBounds(26, 470, 996, 266);
		this.add(cardPendencias);
		JLabel lbldPendenciasTitulo = new JLabel("Pendências de pagamento");
		lbldPendenciasTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lbldPendenciasTitulo.setForeground(new Color(30, 41, 59));
		lbldPendenciasTitulo.setBounds(16, 12, 964, 22);
		cardPendencias.add(lbldPendenciasTitulo);
		JScrollPane spdPendencias = new JScrollPane();
		spdPendencias.setBorder(new LineBorder(new Color(214, 220, 229)));
		spdPendencias.setBounds(16, 44, 964, 206);
		cardPendencias.add(spdPendencias);

		TabelaPadrao tablePendencias = new TabelaPadrao();
		tablePendencias.setModel(new DefaultTableModel(
			new Object[][] {
				{"Pedro Henrique Lima", "Assinatura #4", "80,00", "Pendente"},
				{"Carlos Eduardo Reis", "Assinatura #2", "80,00", "Em atraso"},
				{"Carlos Eduardo Reis", "Atendimento #7", "45,00", "Pendente"},
			},
			new String[] {"Cliente", "Vínculo", "Valor (R$)", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tablePendencias.getColumnModel().getColumn(0).setPreferredWidth(158);
		tablePendencias.getColumnModel().getColumn(1).setPreferredWidth(123);
		tablePendencias.getColumnModel().getColumn(2).setPreferredWidth(108);
		tablePendencias.getColumnModel().getColumn(3).setPreferredWidth(97);
		spdPendencias.setViewportView(tablePendencias);


		configurar();
	}

	/** Recalcula os números a partir dos dados de exemplo (troque pelos DAOs quando o banco existir). */
	private void configurar() {
		lblQtdHoje.setText(String.valueOf(DadosExemplo.contar(DadosExemplo.AGENDAMENTOS, 4, DadosExemplo.HOJE)
				- contarCanceladosHoje()));
		lblQtdAtivas.setText(String.valueOf(DadosExemplo.contar(DadosExemplo.ASSINATURAS, 5, "Ativa")));
		lblQtdPendentes.setText(String.valueOf(DadosExemplo.contar(DadosExemplo.PAGAMENTOS, 6, "Pendente")));
		lblQtdAtraso.setText(String.valueOf(DadosExemplo.contar(DadosExemplo.PAGAMENTOS, 6, "Em atraso")));
	}

	private int contarCanceladosHoje() {
		int n = 0;
		DefaultTableModel m = DadosExemplo.AGENDAMENTOS;
		for (int i = 0; i < m.getRowCount(); i++)
			if (DadosExemplo.HOJE.equals(m.getValueAt(i, 4)) && "Cancelado".equals(m.getValueAt(i, 7))) n++;
		return n;
	}
}
