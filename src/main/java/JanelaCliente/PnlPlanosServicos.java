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

/** Consulta de serviços e planos. */
public class PnlPlanosServicos extends JPanel {
	private static final long serialVersionUID = 1L;

	public PnlPlanosServicos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Planos e serviços");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Serviços oferecidos e planos de assinatura disponíveis (limite de uso entre parênteses).");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);
		Cartao cardServicos = new Cartao();
		cardServicos.setLayout(null);
		cardServicos.setBounds(26, 86, 996, 300);
		this.add(cardServicos);
		JLabel lbldServicosTitulo = new JLabel("Serviços oferecidos");
		lbldServicosTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lbldServicosTitulo.setForeground(new Color(30, 41, 59));
		lbldServicosTitulo.setBounds(16, 12, 964, 22);
		cardServicos.add(lbldServicosTitulo);
		JScrollPane spdServicos = new JScrollPane();
		spdServicos.setBorder(new LineBorder(new Color(214, 220, 229)));
		spdServicos.setBounds(16, 44, 964, 240);
		cardServicos.add(spdServicos);

		TabelaPadrao tableServicos = new TabelaPadrao();
		tableServicos.setModel(new DefaultTableModel(
			new Object[][] {
				{"1", "Corte masculino", "Corte na máquina ou tesoura com acabamento", "45,00", "40"},
				{"2", "Barba", "Barba com toalha quente e navalha", "30,00", "30"},
				{"3", "Corte + Barba", "Combo completo de corte e barba", "65,00", "60"},
				{"4", "Sobrancelha", "Design de sobrancelha com navalha", "15,00", "15"},
				{"5", "Pigmentação", "Pigmentação de barba ou cabelo", "50,00", "45"},
				{"6", "Hidratação capilar", "Tratamento com máscara hidratante", "35,00", "30"},
			},
			new String[] {"ID", "Nome", "Descrição", "Preço (R$)", "Duração (min)"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tableServicos.getColumnModel().getColumn(0).setPreferredWidth(48);
		tableServicos.getColumnModel().getColumn(1).setPreferredWidth(151);
		tableServicos.getColumnModel().getColumn(2).setPreferredWidth(230);
		tableServicos.getColumnModel().getColumn(3).setPreferredWidth(108);
		tableServicos.getColumnModel().getColumn(4).setPreferredWidth(133);
		spdServicos.setViewportView(tableServicos);

		Cartao cardPlanos = new Cartao();
		cardPlanos.setLayout(null);
		cardPlanos.setBounds(26, 400, 996, 336);
		this.add(cardPlanos);
		JLabel lbldPlanosTitulo = new JLabel("Planos de assinatura disponíveis");
		lbldPlanosTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lbldPlanosTitulo.setForeground(new Color(30, 41, 59));
		lbldPlanosTitulo.setBounds(16, 12, 964, 22);
		cardPlanos.add(lbldPlanosTitulo);
		JScrollPane spdPlanos = new JScrollPane();
		spdPlanos.setBorder(new LineBorder(new Color(214, 220, 229)));
		spdPlanos.setBounds(16, 44, 964, 276);
		cardPlanos.add(spdPlanos);

		TabelaPadrao tablePlanos = new TabelaPadrao();
		tablePlanos.setModel(new DefaultTableModel(
			new Object[][] {
				{"1", "Plano Básico", "80,00", "30", "Corte masculino (2)"},
				{"2", "Plano Premium", "150,00", "30", "Corte masculino (Ilimitado); Barba (4); Sobrancelha (2)"},
				{"3", "Plano Trimestral", "210,00", "90", "Corte masculino (6); Barba (3)"},
			},
			new String[] {"ID", "Plano", "Valor (R$)", "Validade (dias)", "Serviços incluídos"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tablePlanos.getColumnModel().getColumn(0).setPreferredWidth(48);
		tablePlanos.getColumnModel().getColumn(1).setPreferredWidth(137);
		tablePlanos.getColumnModel().getColumn(2).setPreferredWidth(108);
		tablePlanos.getColumnModel().getColumn(3).setPreferredWidth(151);
		tablePlanos.getColumnModel().getColumn(4).setPreferredWidth(230);
		spdPlanos.setViewportView(tablePlanos);

	}
}
