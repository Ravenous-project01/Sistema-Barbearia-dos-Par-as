package JanelaCliente;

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

/** Área do cliente. Desenho editável no WindowBuilder (menu lateral + painéis trocados por CardLayout). */
public class AreaCliente extends JFrame {
	private static final long serialVersionUID = 1L;

	public static final String INICIO = "Início";
	public static final String DADOS = "Meus dados";
	public static final String PLANOS = "Planos e serviços";
	public static final String ASSINATURA = "Assinatura";
	public static final String PAGAMENTOS = "Pagamentos";
	public static final String AGENDAMENTOS = "Agendamentos";
	public static final String HISTORICO = "Histórico";

	private JPanel contentPane;
	private JPanel pnlConteudo;
	private ItemMenu btnInicio;
	private ItemMenu btnMeusDados;
	private ItemMenu btnPlanosEServicos;
	private ItemMenu btnAssinatura;
	private ItemMenu btnPagamentos;
	private ItemMenu btnAgendamentos;
	private ItemMenu btnHistorico;

	public AreaCliente() {
		setTitle("Barbearia dos Parças — Cliente");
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

		btnInicio = new ItemMenu("Início");
		btnInicio.setBounds(12, 96, 208, 42);
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(INICIO);
			}
		});
		pnlMenu.add(btnInicio);

		btnMeusDados = new ItemMenu("Meus dados");
		btnMeusDados.setBounds(12, 142, 208, 42);
		btnMeusDados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(DADOS);
			}
		});
		pnlMenu.add(btnMeusDados);

		btnPlanosEServicos = new ItemMenu("Planos e serviços");
		btnPlanosEServicos.setBounds(12, 188, 208, 42);
		btnPlanosEServicos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(PLANOS);
			}
		});
		pnlMenu.add(btnPlanosEServicos);

		btnAssinatura = new ItemMenu("Assinatura");
		btnAssinatura.setBounds(12, 234, 208, 42);
		btnAssinatura.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(ASSINATURA);
			}
		});
		pnlMenu.add(btnAssinatura);

		btnPagamentos = new ItemMenu("Pagamentos");
		btnPagamentos.setBounds(12, 280, 208, 42);
		btnPagamentos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(PAGAMENTOS);
			}
		});
		pnlMenu.add(btnPagamentos);

		btnAgendamentos = new ItemMenu("Agendamentos");
		btnAgendamentos.setBounds(12, 326, 208, 42);
		btnAgendamentos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(AGENDAMENTOS);
			}
		});
		pnlMenu.add(btnAgendamentos);

		btnHistorico = new ItemMenu("Histórico");
		btnHistorico.setBounds(12, 372, 208, 42);
		btnHistorico.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(HISTORICO);
			}
		});
		pnlMenu.add(btnHistorico);

		JLabel lblUsuario = new JLabel("João Pedro Almeida");
		lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblUsuario.setForeground(new Color(255, 255, 255));
		lblUsuario.setBounds(22, 640, 200, 20);
		pnlMenu.add(lblUsuario);
		JLabel lblPerfil = new JLabel("Cliente");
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

		pnlConteudo.add(new PnlInicio(), INICIO);
		pnlConteudo.add(new PnlMeusDados(), DADOS);
		pnlConteudo.add(new PnlPlanosServicos(), PLANOS);
		pnlConteudo.add(new PnlAssinatura(), ASSINATURA);
		pnlConteudo.add(new PnlPagamentos(), PAGAMENTOS);
		pnlConteudo.add(new PnlAgendamentos(), AGENDAMENTOS);
		pnlConteudo.add(new PnlHistorico(), HISTORICO);

		irPara(INICIO);
	}

	/** Mostra a seção pedida (use as constantes desta classe) e destaca o item do menu. */
	public void irPara(String nome) {
		btnInicio.setAtivo(INICIO.equals(nome));
		btnMeusDados.setAtivo(DADOS.equals(nome));
		btnPlanosEServicos.setAtivo(PLANOS.equals(nome));
		btnAssinatura.setAtivo(ASSINATURA.equals(nome));
		btnPagamentos.setAtivo(PAGAMENTOS.equals(nome));
		btnAgendamentos.setAtivo(AGENDAMENTOS.equals(nome));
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
