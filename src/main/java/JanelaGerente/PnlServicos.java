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

import javax.swing.JTable;

/** Serviços. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlServicos extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private CampoTexto txtCodigo;
	private CampoTexto txtNome;
	private JTextArea txaDescricao;
	private CampoTexto txtPrecoR;
	private CampoTexto txtDuracaoEstimadaMin;
	private BotaoArredondado btnSalvarServico;
	private BotaoArredondado btnNovoServico;

	public PnlServicos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Serviços");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Serviços oferecidos, com preço e duração estimada.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);

		Cartao cardTabela = new Cartao();
		cardTabela.setLayout(null);
		cardTabela.setBounds(26, 86, 692, 650);
		this.add(cardTabela);

		txtBusca = new CampoTexto();
		txtBusca.setDica("Buscar...");
		txtBusca.setBounds(16, 14, 230, 32);
		cardTabela.add(txtBusca);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new LineBorder(new Color(214, 220, 229)));
		scrollPane.setBounds(16, 58, 660, 552);
		cardTabela.add(scrollPane);

		table = new TabelaPadrao();
		table.setModel(new DefaultTableModel(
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
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(151);
		table.getColumnModel().getColumn(2).setPreferredWidth(230);
		table.getColumnModel().getColumn(3).setPreferredWidth(108);
		table.getColumnModel().getColumn(4).setPreferredWidth(133);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 620, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 86, 290, 650);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Serviço");
		lblFormTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblFormTitulo.setForeground(new Color(30, 41, 59));
		lblFormTitulo.setBounds(16, 12, 250, 22);
		cardForm.add(lblFormTitulo);
		JLabel lblCodigo = new JLabel("Código");
		lblCodigo.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCodigo.setForeground(new Color(100, 116, 139));
		lblCodigo.setBounds(16, 46, 258, 16);
		cardForm.add(lblCodigo);
		txtCodigo = new CampoTexto();
		txtCodigo.setName("Código");
		txtCodigo.setEditable(false);
		txtCodigo.setBackground(new Color(240, 243, 247));
		txtCodigo.setBounds(16, 63, 258, 30);
		cardForm.add(txtCodigo);

		JLabel lblNome = new JLabel("Nome");
		lblNome.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblNome.setForeground(new Color(100, 116, 139));
		lblNome.setBounds(16, 108, 258, 16);
		cardForm.add(lblNome);
		txtNome = new CampoTexto();
		txtNome.setName("Nome");
		txtNome.setDica("Ex.: Corte masculino");
		txtNome.setBounds(16, 125, 258, 30);
		cardForm.add(txtNome);

		JLabel lblDescricao = new JLabel("Descrição");
		lblDescricao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDescricao.setForeground(new Color(100, 116, 139));
		lblDescricao.setBounds(16, 170, 258, 16);
		cardForm.add(lblDescricao);
		JScrollPane spDescricao = new JScrollPane();
		spDescricao.setBorder(new LineBorder(new Color(214, 220, 229), 1, true));
		spDescricao.setBounds(16, 187, 258, 80);
		cardForm.add(spDescricao);
		txaDescricao = new JTextArea();
		txaDescricao.setName("Descrição");
		txaDescricao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		txaDescricao.setLineWrap(true);
		txaDescricao.setWrapStyleWord(true);
		spDescricao.setViewportView(txaDescricao);

		JLabel lblPrecoR = new JLabel("Preço (R$)");
		lblPrecoR.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblPrecoR.setForeground(new Color(100, 116, 139));
		lblPrecoR.setBounds(16, 282, 258, 16);
		cardForm.add(lblPrecoR);
		txtPrecoR = new CampoTexto();
		txtPrecoR.setName("Preço (R$)");
		txtPrecoR.setDica("0,00");
		txtPrecoR.setBounds(16, 299, 258, 30);
		cardForm.add(txtPrecoR);

		JLabel lblDuracaoEstimadaMin = new JLabel("Duração estimada (min)");
		lblDuracaoEstimadaMin.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDuracaoEstimadaMin.setForeground(new Color(100, 116, 139));
		lblDuracaoEstimadaMin.setBounds(16, 344, 258, 16);
		cardForm.add(lblDuracaoEstimadaMin);
		txtDuracaoEstimadaMin = new CampoTexto();
		txtDuracaoEstimadaMin.setName("Duração estimada (min)");
		txtDuracaoEstimadaMin.setDica("30");
		txtDuracaoEstimadaMin.setBounds(16, 361, 258, 30);
		cardForm.add(txtDuracaoEstimadaMin);

		btnSalvarServico = new BotaoArredondado("Salvar serviço");
		btnSalvarServico.setBackground(new Color(0, 120, 215));
		btnSalvarServico.setBounds(16, 558, 258, 36);
		cardForm.add(btnSalvarServico);

		btnNovoServico = new BotaoArredondado("Novo serviço");
		btnNovoServico.setBackground(new Color(100, 116, 139));
		btnNovoServico.setBounds(16, 600, 258, 36);
		cardForm.add(btnNovoServico);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, null, -1);
		ctrl.campoLeitura(txtCodigo, 0);
		ctrl.campo(txtNome, 1);
		ctrl.campo(txaDescricao, 2);
		ctrl.campo(txtPrecoR, 3);
		ctrl.campo(txtDuracaoEstimadaMin, 4);
		ctrl.botaoSalvar(btnSalvarServico);
		ctrl.botaoNovo(btnNovoServico);
		ctrl.regra(Regras.numeros(3, 4));
	}
}
