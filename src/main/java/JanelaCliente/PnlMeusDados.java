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

/** Dados pessoais do cliente. */
public class PnlMeusDados extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtNome;
	private CampoTexto txtCPF;
	private CampoTexto txtTelefone;
	private CampoTexto txtEMail;
	private CampoTexto txtClienteDesde;
	private JLabel lblStatus;

	public PnlMeusDados() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Meus dados");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("CPF e data de cadastro só podem ser alterados pela barbearia.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);
		Cartao cardDados = new Cartao();
		cardDados.setLayout(null);
		cardDados.setBounds(26, 86, 460, 420);
		this.add(cardDados);
		JLabel lblNome = new JLabel("Nome");
		lblNome.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblNome.setForeground(new Color(100, 116, 139));
		lblNome.setBounds(16, 16, 400, 16);
		cardDados.add(lblNome);
		txtNome = new CampoTexto();
		txtNome.setText("João Pedro Almeida");
		txtNome.setBounds(16, 34, 428, 32);
		cardDados.add(txtNome);

		JLabel lblCPF = new JLabel("CPF");
		lblCPF.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCPF.setForeground(new Color(100, 116, 139));
		lblCPF.setBounds(16, 80, 400, 16);
		cardDados.add(lblCPF);
		txtCPF = new CampoTexto();
		txtCPF.setText("111.222.333-44");
		txtCPF.setEditable(false);
		txtCPF.setBackground(new Color(240, 243, 247));
		txtCPF.setBounds(16, 98, 428, 32);
		cardDados.add(txtCPF);

		JLabel lblTelefone = new JLabel("Telefone");
		lblTelefone.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblTelefone.setForeground(new Color(100, 116, 139));
		lblTelefone.setBounds(16, 144, 400, 16);
		cardDados.add(lblTelefone);
		txtTelefone = new CampoTexto();
		txtTelefone.setText("(81) 99111-0001");
		txtTelefone.setBounds(16, 162, 428, 32);
		cardDados.add(txtTelefone);

		JLabel lblEMail = new JLabel("E-mail");
		lblEMail.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblEMail.setForeground(new Color(100, 116, 139));
		lblEMail.setBounds(16, 208, 400, 16);
		cardDados.add(lblEMail);
		txtEMail = new CampoTexto();
		txtEMail.setText("joao.pedro@email.com");
		txtEMail.setBounds(16, 226, 428, 32);
		cardDados.add(txtEMail);

		JLabel lblClienteDesde = new JLabel("Cliente desde");
		lblClienteDesde.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblClienteDesde.setForeground(new Color(100, 116, 139));
		lblClienteDesde.setBounds(16, 272, 400, 16);
		cardDados.add(lblClienteDesde);
		txtClienteDesde = new CampoTexto();
		txtClienteDesde.setText("10/08/2026");
		txtClienteDesde.setEditable(false);
		txtClienteDesde.setBackground(new Color(240, 243, 247));
		txtClienteDesde.setBounds(16, 290, 428, 32);
		cardDados.add(txtClienteDesde);

		BotaoArredondado btnSalvar = new BotaoArredondado("Salvar alterações");
		btnSalvar.setBackground(new Color(0, 120, 215));
		btnSalvar.setBounds(16, 346, 160, 36);
		cardDados.add(btnSalvar);
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblStatus.setText("Dados atualizados com sucesso.");
				lblStatus.setForeground(new Color(22, 128, 61));
			}
		});

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(190, 346, 250, 36);
		cardDados.add(lblStatus);
	}
}
