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

import javax.swing.JTabbedPane;

/** Planos de assinatura e os serviços incluídos em cada um (Plano_Serviço). */
public class PnlPlanos extends JPanel {
	private static final long serialVersionUID = 1L;

	public PnlPlanos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
		tabbedPane.setBounds(0, 0, 1048, 760);
		this.add(tabbedPane);

		tabbedPane.addTab("Planos", null, new PnlPlanosLista(), null);
		tabbedPane.addTab("Serviços incluídos", null, new PnlPlanoServicos(), null);
	}
}
