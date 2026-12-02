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

/** Detalhes da assinatura do cliente. */
public class PnlAssinatura extends JPanel {
	private static final long serialVersionUID = 1L;

	public PnlAssinatura() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Minha assinatura");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Detalhes e situação do plano contratado.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);
		Cartao cardPlano = new Cartao();
		cardPlano.setLayout(null);
		cardPlano.setBounds(26, 86, 996, 200);
		this.add(cardPlano);
		JLabel lblPlano = new JLabel("Plano Premium");
		lblPlano.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblPlano.setForeground(new Color(30, 41, 59));
		lblPlano.setBounds(16, 14, 300, 30);
		cardPlano.add(lblPlano);
		JLabel lblSituacao = new JLabel("ATIVA");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(22, 128, 61));
		lblSituacao.setBounds(200, 18, 120, 22);
		cardPlano.add(lblSituacao);
		JLabel lblRot0 = new JLabel("Vigência");
		lblRot0.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblRot0.setForeground(new Color(100, 116, 139));
		lblRot0.setBounds(16, 60, 110, 20);
		cardPlano.add(lblRot0);
		JLabel lblVal0 = new JLabel("15/10/2026 a 14/11/2026");
		lblVal0.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblVal0.setForeground(new Color(30, 41, 59));
		lblVal0.setBounds(130, 60, 600, 20);
		cardPlano.add(lblVal0);
		JLabel lblRot1 = new JLabel("Valor");
		lblRot1.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblRot1.setForeground(new Color(100, 116, 139));
		lblRot1.setBounds(16, 90, 110, 20);
		cardPlano.add(lblRot1);
		JLabel lblVal1 = new JLabel("R$ 150,00");
		lblVal1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblVal1.setForeground(new Color(30, 41, 59));
		lblVal1.setBounds(130, 90, 600, 20);
		cardPlano.add(lblVal1);
		JLabel lblRot2 = new JLabel("Validade");
		lblRot2.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblRot2.setForeground(new Color(100, 116, 139));
		lblRot2.setBounds(16, 120, 110, 20);
		cardPlano.add(lblRot2);
		JLabel lblVal2 = new JLabel("30 dias");
		lblVal2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblVal2.setForeground(new Color(30, 41, 59));
		lblVal2.setBounds(130, 120, 600, 20);
		cardPlano.add(lblVal2);
		JLabel lblRot3 = new JLabel("Condições");
		lblRot3.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblRot3.setForeground(new Color(100, 116, 139));
		lblRot3.setBounds(16, 150, 110, 20);
		cardPlano.add(lblRot3);
		JLabel lblVal3 = new JLabel("Corte ilimitado; barba limitada a 4 por mês");
		lblVal3.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblVal3.setForeground(new Color(30, 41, 59));
		lblVal3.setBounds(130, 150, 600, 20);
		cardPlano.add(lblVal3);

		Cartao cardUso = new Cartao();
		cardUso.setLayout(null);
		cardUso.setBounds(26, 300, 996, 260);
		this.add(cardUso);
		JLabel lbldUsoTitulo = new JLabel("Uso dos serviços incluídos");
		lbldUsoTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lbldUsoTitulo.setForeground(new Color(30, 41, 59));
		lbldUsoTitulo.setBounds(16, 12, 964, 22);
		cardUso.add(lbldUsoTitulo);
		JScrollPane spdUso = new JScrollPane();
		spdUso.setBorder(new LineBorder(new Color(214, 220, 229)));
		spdUso.setBounds(16, 44, 964, 200);
		cardUso.add(spdUso);

		TabelaPadrao tableUso = new TabelaPadrao();
		tableUso.setModel(new DefaultTableModel(
			new Object[][] {
				{"Corte masculino", "Ilimitado", "1", "—"},
				{"Barba", "4", "1", "3"},
				{"Sobrancelha", "2", "0", "2"},
			},
			new String[] {"Serviço", "Limite", "Usados", "Restantes"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tableUso.getColumnModel().getColumn(0).setPreferredWidth(130);
		tableUso.getColumnModel().getColumn(1).setPreferredWidth(87);
		tableUso.getColumnModel().getColumn(2).setPreferredWidth(73);
		tableUso.getColumnModel().getColumn(3).setPreferredWidth(99);
		spdUso.setViewportView(tableUso);

	}
}
