package JanelaDeLogin;

import java.awt.EventQueue;

import javax.swing.JFrame;
import org.jdesktop.swingx.JXTitledPanel;
import org.jdesktop.swingx.JXLoginPane;
import org.jdesktop.swingx.JXLabel;
import java.awt.Font;
import org.jdesktop.swingx.JXTitledSeparator;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Button;
import java.awt.Canvas;
import javax.swing.Box;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import java.awt.SystemColor;
import org.jdesktop.swingx.JXImageView;
import java.awt.Toolkit;
import org.jdesktop.swingx.JXTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;

public class Janela_registro {

	private JFrame frame;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JPasswordField passwordField;
	private JPasswordField passwordField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Janela_registro window = new Janela_registro();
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
	public Janela_registro() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 497, 398);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		lblNewLabel_1 = new JLabel("Registre-se");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 42));
		lblNewLabel_1.setBounds(127, 136, 242, 51);
		frame.getContentPane().add(lblNewLabel_1);
		
		lblNewLabel = new JLabel("Registre-se");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 42));
		lblNewLabel.setBounds(125, 139, 242, 51);
		frame.getContentPane().add(lblNewLabel);
		
		JXTextField textField = new JXTextField();
		textField.setVerifyInputWhenFocusTarget(false);
		textField.setEnabled(false);
		textField.setEditable(false);
		textField.setBackground(new Color(184, 134, 11));
		textField.setBorder(new BevelBorder(BevelBorder.RAISED, new Color(218, 165, 32), new Color(184, 134, 11), new Color(184, 134, 11), new Color(184, 134, 11)));
		textField.setAutoscrolls(false);
		textField.setBounds(0, 134, 481, 60);
		frame.getContentPane().add(textField);
		
		textField_2 = new JTextField();
		textField_2.setBorder(UIManager.getBorder("ScrollPane.border"));
		textField_2.setBounds(76, 203, 247, 20);
		frame.getContentPane().add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		textField_3.setBorder(UIManager.getBorder("ScrollPane.border"));
		textField_3.setColumns(10);
		textField_3.setBounds(76, 234, 247, 20);
		frame.getContentPane().add(textField_3);
		
		textField_4 = new JTextField();
		textField_4.setBorder(UIManager.getBorder("ScrollPane.border"));
		textField_4.setColumns(10);
		textField_4.setBounds(76, 265, 247, 20);
		frame.getContentPane().add(textField_4);
		
		passwordField = new JPasswordField();
		passwordField.setBorder(UIManager.getBorder("ScrollPane.border"));
		passwordField.setBounds(76, 297, 247, 20);
		frame.getContentPane().add(passwordField);
		
		passwordField_1 = new JPasswordField();
		passwordField_1.setBorder(UIManager.getBorder("ScrollPane.border"));
		passwordField_1.setBounds(76, 328, 247, 20);
		frame.getContentPane().add(passwordField_1);
		
		JLabel lblNewLabel_2 = new JLabel("Nome:");
		lblNewLabel_2.setBounds(20, 206, 46, 14);
		frame.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("Email:");
		lblNewLabel_2_1.setBounds(20, 237, 46, 14);
		frame.getContentPane().add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_2_2 = new JLabel("Conf. email:");
		lblNewLabel_2_2.setBounds(10, 255, 78, 34);
		frame.getContentPane().add(lblNewLabel_2_2);
		
		JLabel lblNewLabel_2_3 = new JLabel("Senha:");
		lblNewLabel_2_3.setBounds(20, 300, 46, 14);
		frame.getContentPane().add(lblNewLabel_2_3);
		
		JLabel lblNewLabel_2_4 = new JLabel("Conf. senha:");
		lblNewLabel_2_4.setBounds(10, 331, 68, 14);
		frame.getContentPane().add(lblNewLabel_2_4);
		
		JButton btnNewButton = new JButton("Confirmar");
		btnNewButton.setForeground(new Color(0, 100, 0));
		btnNewButton.setBorder(new LineBorder(new Color(0, 128, 0), 3, true));
		btnNewButton.setBackground(UIManager.getColor("Button.light"));
		btnNewButton.setBounds(333, 327, 70, 23);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnCancelar = new JButton("cancelar");
		btnCancelar.setForeground(new Color(139, 0, 0));
		btnCancelar.setBorder(new LineBorder(new Color(139, 0, 0), 3, true));
		btnCancelar.setBounds(411, 327, 70, 23);
		frame.getContentPane().add(btnCancelar);
		
		JTextArea txtrAoCriarA = new JTextArea();
		txtrAoCriarA.setText("ao criar a nova conta\r\n no sistema você \r\nconcorda com as \r\nnossas políticas de\r\n privacidade de \r\ndados e de \r\nresponsabilidade.");
		txtrAoCriarA.setAutoscrolls(false);
		txtrAoCriarA.setBounds(333, 202, 143, 120);
		frame.getContentPane().add(txtrAoCriarA);
		
		JXTextField textField_1 = new JXTextField();
		textField_1.setAutoscrolls(false);
		textField_1.setEnabled(false);
		textField_1.setEditable(false);
		textField_1.setBackground(new Color(230, 230, 250));
		textField_1.setBounds(0, 185, 481, 174);
		frame.getContentPane().add(textField_1);
		
		JXImageView imageView = new JXImageView();
		imageView.setImage(Toolkit.getDefaultToolkit().getImage(Janela_registro.class.getResource("/ImagensEIcones/Banner Premium de Barbearia.png")));
		imageView.setBounds(-2, -18, 489, 518);
		frame.getContentPane().add(imageView);
	}
}
