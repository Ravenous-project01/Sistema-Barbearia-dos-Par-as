package JanelaGerente;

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

/** Área do gerente. Desenho editável no WindowBuilder (menu lateral + painéis trocados por CardLayout). */
public class AreaGerente extends JFrame {
	private static final long serialVersionUID = 1L;

	public static final String PAINEL = "Painel";
	public static final String CLIENTES = "Clientes";
	public static final String BARBEIROS = "Barbeiros";
	public static final String SERVICOS = "Serviços";
	public static final String PLANOS = "Planos";
	public static final String ASSINATURAS = "Assinaturas";
	public static final String AGENDAMENTOS = "Agendamentos";
	public static final String PAGAMENTOS = "Pagamentos";
	public static final String ATENDIMENTOS = "Atendimentos";

	private JPanel contentPane;
	private JPanel pnlConteudo;
	private ItemMenu btnPainel;
	private ItemMenu btnClientes;
	private ItemMenu btnBarbeiros;
	private ItemMenu btnServicos;
	private ItemMenu btnPlanos;
	private ItemMenu btnAssinaturas;
	private ItemMenu btnAgendamentos;
	private ItemMenu btnPagamentos;
	private ItemMenu btnAtendimentos;

	public AreaGerente() {
		setTitle("Barbearia dos Parças — Gerente");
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

		btnPainel = new ItemMenu("Painel");
		btnPainel.setBounds(12, 96, 208, 42);
		btnPainel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(PAINEL);
			}
		});
		pnlMenu.add(btnPainel);

		btnClientes = new ItemMenu("Clientes");
		btnClientes.setBounds(12, 142, 208, 42);
		btnClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(CLIENTES);
			}
		});
		pnlMenu.add(btnClientes);

		btnBarbeiros = new ItemMenu("Barbeiros");
		btnBarbeiros.setBounds(12, 188, 208, 42);
		btnBarbeiros.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(BARBEIROS);
			}
		});
		pnlMenu.add(btnBarbeiros);

		btnServicos = new ItemMenu("Serviços");
		btnServicos.setBounds(12, 234, 208, 42);
		btnServicos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(SERVICOS);
			}
		});
		pnlMenu.add(btnServicos);

		btnPlanos = new ItemMenu("Planos");
		btnPlanos.setBounds(12, 280, 208, 42);
		btnPlanos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(PLANOS);
			}
		});
		pnlMenu.add(btnPlanos);

		btnAssinaturas = new ItemMenu("Assinaturas");
		btnAssinaturas.setBounds(12, 326, 208, 42);
		btnAssinaturas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(ASSINATURAS);
			}
		});
		pnlMenu.add(btnAssinaturas);

		btnAgendamentos = new ItemMenu("Agendamentos");
		btnAgendamentos.setBounds(12, 372, 208, 42);
		btnAgendamentos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(AGENDAMENTOS);
			}
		});
		pnlMenu.add(btnAgendamentos);

		btnPagamentos = new ItemMenu("Pagamentos");
		btnPagamentos.setBounds(12, 418, 208, 42);
		btnPagamentos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(PAGAMENTOS);
			}
		});
		pnlMenu.add(btnPagamentos);

		btnAtendimentos = new ItemMenu("Atendimentos");
		btnAtendimentos.setBounds(12, 464, 208, 42);
		btnAtendimentos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				irPara(ATENDIMENTOS);
			}
		});
		pnlMenu.add(btnAtendimentos);

		JLabel lblUsuario = new JLabel("Marcos Vinícius");
		lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblUsuario.setForeground(new Color(255, 255, 255));
		lblUsuario.setBounds(22, 640, 200, 20);
		pnlMenu.add(lblUsuario);
		JLabel lblPerfil = new JLabel("Gerente");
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

		pnlConteudo.add(new PnlPainel(), PAINEL);
		pnlConteudo.add(new PnlClientes(), CLIENTES);
		pnlConteudo.add(new PnlBarbeiros(), BARBEIROS);
		pnlConteudo.add(new PnlServicos(), SERVICOS);
		pnlConteudo.add(new PnlPlanos(), PLANOS);
		pnlConteudo.add(new PnlAssinaturas(), ASSINATURAS);
		pnlConteudo.add(new PnlAgendamentos(), AGENDAMENTOS);
		pnlConteudo.add(new PnlPagamentos(), PAGAMENTOS);
		pnlConteudo.add(new PnlAtendimentos(), ATENDIMENTOS);

		irPara(PAINEL);
	}

	/** Mostra a seção pedida (use as constantes desta classe) e destaca o item do menu. */
	public void irPara(String nome) {
		btnPainel.setAtivo(PAINEL.equals(nome));
		btnClientes.setAtivo(CLIENTES.equals(nome));
		btnBarbeiros.setAtivo(BARBEIROS.equals(nome));
		btnServicos.setAtivo(SERVICOS.equals(nome));
		btnPlanos.setAtivo(PLANOS.equals(nome));
		btnAssinaturas.setAtivo(ASSINATURAS.equals(nome));
		btnAgendamentos.setAtivo(AGENDAMENTOS.equals(nome));
		btnPagamentos.setAtivo(PAGAMENTOS.equals(nome));
		btnAtendimentos.setAtivo(ATENDIMENTOS.equals(nome));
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
