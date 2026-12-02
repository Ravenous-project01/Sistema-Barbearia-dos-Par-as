package JanelaDeLogin;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import com.jgoodies.forms.layout.FormSpecs;
import javax.swing.JPasswordField;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EtchedBorder;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.UIManager;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Image;

import javax.swing.SwingConstants;
import java.awt.Cursor;
import javax.swing.ImageIcon;
import java.awt.Canvas;

import org.jdesktop.swingx.SwingXUtilities;
import org.jdesktop.swingx.JXImageView;
import java.awt.Toolkit;
import org.jdesktop.swingx.JXPanel;
import org.jdesktop.swingx.ScrollableSizeHint;
import java.awt.FlowLayout;
import org.jdesktop.swingx.painter.ImagePainter;
import org.jdesktop.swingx.JXLabel;
import org.jdesktop.swingx.JXLabel.TextAlignment;
import org.jdesktop.swingx.JXGraph;
import org.jdesktop.swingx.JXHyperlink;
import org.jdesktop.swingx.JXFrame;
import org.jdesktop.swingx.JXButton;

public class Janela_login {

	private JFrame frame;
	private JTextField textField;
	private JPasswordField passwordField;
	private ImageIcon getScaledIcon(String path, int width, int height) {
	    Image img = new ImageIcon(getClass().getResource(path)).getImage();
	    return new ImageIcon(img.getScaledInstance(width, height, Image.SCALE_SMOOTH));
	};

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Janela_login window = new Janela_login();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Janela_login() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		frame.getContentPane().setBackground(UIManager.getColor("InternalFrame.activeBorderColor"));
		frame.setBounds(100, 100, 464, 379);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		textField = new JTextField();
		textField.setForeground(UIManager.getColor("CheckBox.foreground"));
		textField.setBackground(UIManager.getColor("FormattedTextField.selectionForeground"));
		textField.setBorder(new CompoundBorder(new LineBorder(UIManager.getColor("CheckBox.darkShadow"), 3, true), new MatteBorder(1, 1, 5, 5, (Color) UIManager.getColor("CheckBox.darkShadow"))));
		textField.setToolTipText("Dige seu Email ou login");
		textField.setBounds(246, 101, 177, 32);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setForeground(UIManager.getColor("CheckBox.foreground"));
		passwordField.setBackground(UIManager.getColor("Button.background"));
		passwordField.setBorder(new CompoundBorder(new LineBorder(UIManager.getColor("CheckBox.darkShadow"), 3, true), new MatteBorder(1, 1, 5, 5, (Color) UIManager.getColor("CheckBox.darkShadow"))));
		passwordField.setBounds(246, 174, 177, 32);
		frame.getContentPane().add(passwordField);
		
		JButton btnNewButton = new JButton("Confirmar");
		btnNewButton.setBackground(UIManager.getColor("Button.light"));
		btnNewButton.setForeground(new Color(0, 100, 0));
		btnNewButton.setBorder(new LineBorder(new Color(0, 128, 0), 3, true));
		btnNewButton.setBounds(244, 217, 70, 23);
		frame.getContentPane().add(btnNewButton);
		// TODO: trocar pela autenticação real (banco de dados). Por enquanto o login só escolhe a área para a prévia do design:
		// nome começando com "gerente" abre o gerente, "barbeiro" abre o barbeiro e qualquer outro abre o cliente.
		btnNewButton.addActionListener(e -> {
			String usuario = textField.getText().trim().toLowerCase();
			frame.dispose();
			if (usuario.startsWith("gerente")) new JanelaGerente.AreaGerente().setVisible(true);
			else if (usuario.startsWith("barbeiro")) new JanelaBarbeiro.AreaBarbeiro().setVisible(true);
			else new JanelaCliente.AreaCliente().setVisible(true);
		});
		
		JButton btnApagar = new JButton("Apagar");
		btnApagar.setForeground(new Color(139, 0, 0));
		btnApagar.setBorder(new LineBorder(new Color(139, 0, 0), 3, true));
		btnApagar.setBounds(353, 217, 70, 23);
		frame.getContentPane().add(btnApagar);
		btnApagar.addActionListener(e -> { textField.setText(""); passwordField.setText(""); });
		
		JLabel lblNewLabel = new JLabel("Login");
		lblNewLabel.setForeground(UIManager.getColor("CheckBox.foreground"));
		lblNewLabel.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Arial Black", Font.BOLD, 32));
		lblNewLabel.setBounds(251, 10, 169, 57);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Nome:");
		lblNewLabel_1.setForeground(UIManager.getColor("CheckBox.foreground"));
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(246, 79, 47, 16);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Senha:");
		lblNewLabel_1_1.setForeground(UIManager.getColor("CheckBox.foreground"));
		lblNewLabel_1_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblNewLabel_1_1.setBounds(246, 154, 47, 16);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_2 = new JLabel("não possui login? clique em ");
		lblNewLabel_2.setForeground(UIManager.getColor("CheckBox.foreground"));
		lblNewLabel_2.setBounds(254, 255, 176, 14);
		frame.getContentPane().add(lblNewLabel_2);
		
		JXHyperlink hprlnkCriar = new JXHyperlink();
		hprlnkCriar.setFont(new Font("Tahoma", Font.ITALIC, 11));
		hprlnkCriar.setText("Criar");
		hprlnkCriar.setBounds(387, 246, 35, 32);
		frame.getContentPane().add(hprlnkCriar);
		hprlnkCriar.addActionListener(e -> { frame.dispose(); Janela_registro.main(new String[0]); });
		
		JXImageView imageView = new JXImageView();
		imageView.setImage(Toolkit.getDefaultToolkit().getImage(Janela_login.class.getResource("/ImagensEIcones/360_F_280152178_Syn5plOpbV1ijffvGuUmm8sjDaJofqox.png")));
		imageView.setBounds(0, 0, 240, 340);
		frame.getContentPane().add(imageView);
		
		JLabel lblNewLabel_3 = new JLabel("Login");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setForeground(UIManager.getColor("Button.darkShadow"));
		lblNewLabel_3.setFont(new Font("Arial Black", Font.BOLD, 32));
		lblNewLabel_3.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
		lblNewLabel_3.setBounds(254, 11, 169, 57);
		frame.getContentPane().add(lblNewLabel_3);
	}
}
