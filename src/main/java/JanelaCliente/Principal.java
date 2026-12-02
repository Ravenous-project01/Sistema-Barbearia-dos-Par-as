package JanelaCliente;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import org.jdesktop.swingx.JXImageView;
import org.jdesktop.swingx.JXButton;
import javax.swing.JToolBar;
import java.awt.Button;
import org.jdesktop.swingx.painter.ShapePainter;
import java.awt.Insets;
import javax.swing.JLabel;
import java.awt.SystemColor;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import javax.swing.border.SoftBevelBorder;
import javax.swing.UIManager;
import java.awt.Toolkit;
import java.awt.Font;
import com.jgoodies.forms.factories.DefaultComponentFactory;

public class Principal {

	private JFrame frame;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal window = new Principal();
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
	public Principal() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 700, 430);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JXImageView imageView_1 = new JXImageView();
		imageView_1.setImage(Toolkit.getDefaultToolkit().getImage(Principal.class.getResource("/ImagensEIcones/icone_perfil_40x40.png")));
		imageView_1.setBounds(22, 9, 40, 40);
		frame.getContentPane().add(imageView_1);
		
		JLabel lblNewLabel = new JLabel("Nome do usuário");
		lblNewLabel.setFont(new Font("Tahoma", Font.ITALIC, 16));
		lblNewLabel.setBounds(75, 25, 198, 21);
		frame.getContentPane().add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel.setBounds(415, 49, 269, 342);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JXImageView imageView = new JXImageView();
		imageView.setImage(Toolkit.getDefaultToolkit().getImage(Principal.class.getResource("/ImagensEIcones/Gemini_Generated_Image_qwtrfeqwtrfeqwtr.jpg")));
		imageView.setBounds(0, 2, 277, 340);
		panel.add(imageView);
		
		JXButton btnConsultarDados = new JXButton();
		btnConsultarDados.setText("Consultar dados");
		btnConsultarDados.setBorder(new SoftBevelBorder(BevelBorder.RAISED, SystemColor.inactiveCaption, SystemColor.activeCaption, SystemColor.textHighlight, UIManager.getColor("RadioButtonMenuItem.selectionBackground")));
		btnConsultarDados.setBackground(SystemColor.textHighlight);
		btnConsultarDados.setBounds(113, 183, 116, 37);
		frame.getContentPane().add(btnConsultarDados);
		btnConsultarDados.addActionListener(e -> { frame.dispose(); AreaCliente area = new AreaCliente(); area.irPara(AreaCliente.DADOS); area.setVisible(true); });
		
		JXButton btnPlanosEServios = new JXButton();
		btnPlanosEServios.setText("Planos e serviços");
		btnPlanosEServios.setBorder(new SoftBevelBorder(BevelBorder.RAISED, SystemColor.inactiveCaption, SystemColor.activeCaption, SystemColor.textHighlight, UIManager.getColor("RadioButtonMenuItem.selectionBackground")));
		btnPlanosEServios.setBackground(SystemColor.textHighlight);
		btnPlanosEServios.setBounds(263, 183, 116, 37);
		frame.getContentPane().add(btnPlanosEServios);
		btnPlanosEServios.addActionListener(e -> { frame.dispose(); AreaCliente area = new AreaCliente(); area.irPara(AreaCliente.PLANOS); area.setVisible(true); });
		
		JXButton btnAssinaturas = new JXButton();
		btnAssinaturas.setText("Assinaturas");
		btnAssinaturas.setBorder(new SoftBevelBorder(BevelBorder.RAISED, SystemColor.inactiveCaption, SystemColor.activeCaption, SystemColor.textHighlight, UIManager.getColor("RadioButtonMenuItem.selectionBackground")));
		btnAssinaturas.setBackground(SystemColor.textHighlight);
		btnAssinaturas.setBounds(113, 238, 116, 37);
		frame.getContentPane().add(btnAssinaturas);
		btnAssinaturas.addActionListener(e -> { frame.dispose(); AreaCliente area = new AreaCliente(); area.irPara(AreaCliente.ASSINATURA); area.setVisible(true); });
		
		JXButton btnPagamentos = new JXButton();
		btnPagamentos.setText("Pagamentos");
		btnPagamentos.setBorder(new SoftBevelBorder(BevelBorder.RAISED, SystemColor.inactiveCaption, SystemColor.activeCaption, SystemColor.textHighlight, UIManager.getColor("RadioButtonMenuItem.selectionBackground")));
		btnPagamentos.setBackground(SystemColor.textHighlight);
		btnPagamentos.setBounds(263, 238, 116, 37);
		frame.getContentPane().add(btnPagamentos);
		btnPagamentos.addActionListener(e -> { frame.dispose(); AreaCliente area = new AreaCliente(); area.irPara(AreaCliente.PAGAMENTOS); area.setVisible(true); });
		
		textField = new JTextField();
		textField.setFocusable(false);
		textField.setFocusTraversalKeysEnabled(false);
		textField.setEnabled(false);
		textField.setEditable(false);
		textField.setAutoscrolls(false);
		textField.setBorder(new LineBorder(SystemColor.activeCaption));
		textField.setBackground(SystemColor.activeCaption);
		textField.setBounds(82, 0, 602, 49);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setFocusable(false);
		textField_1.setFocusTraversalKeysEnabled(false);
		textField_1.setEnabled(false);
		textField_1.setEditable(false);
		textField_1.setColumns(10);
		textField_1.setBorder(new LineBorder(SystemColor.activeCaption));
		textField_1.setBackground(SystemColor.activeCaption);
		textField_1.setAutoscrolls(false);
		textField_1.setBounds(0, 0, 82, 391);
		frame.getContentPane().add(textField_1);
		
		JXButton btnSeuHistrico = new JXButton();
		btnSeuHistrico.setText("Seu histórico");
		btnSeuHistrico.setBorder(new SoftBevelBorder(BevelBorder.RAISED, SystemColor.inactiveCaption, SystemColor.activeCaption, SystemColor.textHighlight, UIManager.getColor("RadioButtonMenuItem.selectionBackground")));
		btnSeuHistrico.setBackground(SystemColor.textHighlight);
		btnSeuHistrico.setBounds(263, 295, 116, 37);
		frame.getContentPane().add(btnSeuHistrico);
		btnSeuHistrico.addActionListener(e -> { frame.dispose(); AreaCliente area = new AreaCliente(); area.irPara(AreaCliente.HISTORICO); area.setVisible(true); });
		
		JXButton btnAgendamentos = new JXButton();
		btnAgendamentos.setText("Agendamentos");
		btnAgendamentos.setBorder(new SoftBevelBorder(BevelBorder.RAISED, SystemColor.inactiveCaption, SystemColor.activeCaption, SystemColor.textHighlight, UIManager.getColor("RadioButtonMenuItem.selectionBackground")));
		btnAgendamentos.setBackground(SystemColor.textHighlight);
		btnAgendamentos.setBounds(113, 295, 116, 37);
		frame.getContentPane().add(btnAgendamentos);
		btnAgendamentos.addActionListener(e -> { frame.dispose(); AreaCliente area = new AreaCliente(); area.irPara(AreaCliente.AGENDAMENTOS); area.setVisible(true); });
		
		JLabel lblNewJgoodiesTitle = DefaultComponentFactory.getInstance().createTitle("Bem vindo!!");
		lblNewJgoodiesTitle.setFont(new Font("Roboto", Font.BOLD, 28));
		lblNewJgoodiesTitle.setBounds(173, 89, 155, 57);
		frame.getContentPane().add(lblNewJgoodiesTitle);
	}

	public JFrame getFrame() {
		return frame;
	}
}
