package JanelaBarbeiro;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import ui.BotaoArredondado;
import ui.ItemMenu;

/** Área do barbeiro. Desenho editável no WindowBuilder (menu lateral + painéis trocados por CardLayout). */
public class AreaBarbeiro extends JFrame {
	private static final long serialVersionUID = 1L;

	public static final String AGENDA = "Minha agenda";
	public static final String REGISTRAR = "Registrar atendimento";
	public static final String HISTORICO = "Histórico";

	private JPanel contentPane;
	private JPanel pnlConteudo;
	private ItemMenu btnMinhaAgenda;
	private ItemMenu btnRegistrarAtendimento;
	private ItemMenu btnHistorico;

	public AreaBarbeiro() {
		setTitle("Barbearia dos Parças — Barbeiro");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(false);
		setBounds(100, 100, 1296, 799);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(243, 245, 249));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JPanel pnlMenu = new JPanel();
		pnlMenu.setBackground(new Color(30, 41, 59));
		pnlMenu.setBounds(0, 0, 232, 760);
		pnlMenu.setLayout(null);
		contentPane.add(pnlMenu);

		JLabel lblLogo1 = new JLabel("BARBEARIA");
		lblLogo1.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblLogo1.setForeground(new Color(255, 255, 255));
		lblLogo1.setBounds(22, 22, 200, 28);
		pnlMenu.add(lblLogo1);
		JLabel lblLogo2 = new JLabel("dos Parças");
		lblLogo2.setFont(new Font("Segoe UI", Font.ITALIC, 15));
		lblLogo2.setForeground(new Color(148, 190, 235));
		lblLogo2.setBounds(22, 48, 200, 22);
		pnlMenu.add(lblLogo2);

		btnMinhaAgenda = new ItemMenu("Minha agenda");
		btnMinhaAgenda.setBounds(12, 96, 208, 42);
		btnMinhaAgenda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(AGENDA);
			}
		});
		pnlMenu.add(btnMinhaAgenda);

		btnRegistrarAtendimento = new ItemMenu("Registrar atendimento");
		btnRegistrarAtendimento.setBounds(12, 142, 208, 42);
		btnRegistrarAtendimento.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(REGISTRAR);
			}
		});
		pnlMenu.add(btnRegistrarAtendimento);

		btnHistorico = new ItemMenu("Histórico");
		btnHistorico.setBounds(12, 188, 208, 42);
		btnHistorico.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(HISTORICO);
			}
		});
		pnlMenu.add(btnHistorico);

		JLabel lblUsuario = new JLabel("Rafael Lima");
		lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblUsuario.setForeground(new Color(255, 255, 255));
		lblUsuario.setBounds(22, 640, 200, 20);
		pnlMenu.add(lblUsuario);
		JLabel lblPerfil = new JLabel("Barbeiro");
		lblPerfil.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblPerfil.setForeground(new Color(148, 163, 184));
		lblPerfil.setBounds(22, 660, 200, 20);
		pnlMenu.add(lblPerfil);
		BotaoArredondado btnSair = new BotaoArredondado("Sair");
		btnSair.setBackground(new Color(71, 85, 105));
		btnSair.setBounds(22, 692, 188, 36);
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sair();
			}
		});
		pnlMenu.add(btnSair);

		pnlConteudo = new JPanel();
		pnlConteudo.setBounds(232, 0, 1048, 760);
		pnlConteudo.setLayout(new CardLayout(0, 0));
		contentPane.add(pnlConteudo);

		pnlConteudo.add(new PnlAgenda(), AGENDA);
		pnlConteudo.add(new PnlRegistrarAtendimento(), REGISTRAR);
		pnlConteudo.add(new PnlHistorico(), HISTORICO);

		irPara(AGENDA);
	}

	/** Mostra a seção pedida (use as constantes desta classe) e destaca o item do menu. */
	public void irPara(String nome) {
		btnMinhaAgenda.setAtivo(AGENDA.equals(nome));
		btnRegistrarAtendimento.setAtivo(REGISTRAR.equals(nome));
		btnHistorico.setAtivo(HISTORICO.equals(nome));
		((CardLayout) pnlConteudo.getLayout()).show(pnlConteudo, nome);
	}

	/** Volta para a tela de login (JanelaDeLogin.Janela_login), se existir no projeto. */
	private void sair() {
		dispose();
		try {
			Class.forName("JanelaDeLogin.Janela_login").getMethod("main", String[].class).invoke(null, (Object) new String[0]);
		} catch (Exception ex) {
			// sem o módulo de login: apenas fecha a janela
		}
	}
}
