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

/** Início do cliente. */
public class PnlInicio extends JPanel {
	private static final long serialVersionUID = 1L;

	public PnlInicio() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Bem-vindo, João!");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Resumo da sua conta na Barbearia dos Parças.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);
		Cartao cardProximo = new Cartao();
		cardProximo.setLayout(null);
		cardProximo.setBounds(26, 86, 323, 86);
		this.add(cardProximo);
		JLabel lbldProximoRotulo = new JLabel("Próximo agendamento");
		lbldProximoRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lbldProximoRotulo.setForeground(new Color(100, 116, 139));
		lbldProximoRotulo.setBounds(16, 12, 291, 18);
		cardProximo.add(lbldProximoRotulo);
		JLabel lbldProximoValor = new JLabel("05/11 · 14:00");
		lbldProximoValor.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lbldProximoValor.setForeground(new Color(0, 120, 215));
		lbldProximoValor.setBounds(16, 36, 291, 40);
		cardProximo.add(lbldProximoValor);

		Cartao cardAssinatura = new Cartao();
		cardAssinatura.setLayout(null);
		cardAssinatura.setBounds(362, 86, 323, 86);
		this.add(cardAssinatura);
		JLabel lbldAssinaturaRotulo = new JLabel("Assinatura");
		lbldAssinaturaRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lbldAssinaturaRotulo.setForeground(new Color(100, 116, 139));
		lbldAssinaturaRotulo.setBounds(16, 12, 291, 18);
		cardAssinatura.add(lbldAssinaturaRotulo);
		JLabel lbldAssinaturaValor = new JLabel("Plano Premium");
		lbldAssinaturaValor.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lbldAssinaturaValor.setForeground(new Color(22, 128, 61));
		lbldAssinaturaValor.setBounds(16, 36, 291, 40);
		cardAssinatura.add(lbldAssinaturaValor);

		Cartao cardPendentes = new Cartao();
		cardPendentes.setLayout(null);
		cardPendentes.setBounds(698, 86, 324, 86);
		this.add(cardPendentes);
		JLabel lbldPendentesRotulo = new JLabel("Pagamentos pendentes");
		lbldPendentesRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lbldPendentesRotulo.setForeground(new Color(100, 116, 139));
		lbldPendentesRotulo.setBounds(16, 12, 292, 18);
		cardPendentes.add(lbldPendentesRotulo);
		JLabel lbldPendentesValor = new JLabel("0");
		lbldPendentesValor.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lbldPendentesValor.setForeground(new Color(30, 41, 59));
		lbldPendentesValor.setBounds(16, 36, 292, 40);
		cardPendentes.add(lbldPendentesValor);

		Cartao cardHorarios = new Cartao();
		cardHorarios.setLayout(null);
		cardHorarios.setBounds(26, 186, 996, 300);
		this.add(cardHorarios);
		JLabel lbldHorariosTitulo = new JLabel("Seus próximos horários");
		lbldHorariosTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lbldHorariosTitulo.setForeground(new Color(30, 41, 59));
		lbldHorariosTitulo.setBounds(16, 12, 964, 22);
		cardHorarios.add(lbldHorariosTitulo);
		JScrollPane spdHorarios = new JScrollPane();
		spdHorarios.setBorder(new LineBorder(new Color(214, 220, 229)));
		spdHorarios.setBounds(16, 44, 964, 240);
		cardHorarios.add(spdHorarios);

		TabelaPadrao tableHorarios = new TabelaPadrao();
		tableHorarios.setModel(new DefaultTableModel(
			new Object[][] {
				{"05/11/2026", "14:00", "Corte masculino", "Rafael Lima", "Confirmado"},
			},
			new String[] {"Data", "Horário", "Serviço", "Barbeiro", "Situação"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tableHorarios.getColumnModel().getColumn(0).setPreferredWidth(95);
		tableHorarios.getColumnModel().getColumn(1).setPreferredWidth(82);
		tableHorarios.getColumnModel().getColumn(2).setPreferredWidth(130);
		tableHorarios.getColumnModel().getColumn(3).setPreferredWidth(102);
		tableHorarios.getColumnModel().getColumn(4).setPreferredWidth(106);
		spdHorarios.setViewportView(tableHorarios);

	}
}
