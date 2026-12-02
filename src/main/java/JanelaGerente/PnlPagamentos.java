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

/** Pagamentos. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlPagamentos extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbFiltro;
	private JComboBox<String> cmbCliente;
	private CampoTexto txtAssinaturaOuAtendimento;
	private CampoTexto txtValorR;
	private CampoTexto txtDataDoPagamento;
	private JComboBox<String> cmbFormaDePagamento;
	private JComboBox<String> cmbSituacao;
	private CampoTexto txtRegistradoPor;
	private BotaoArredondado btnRegistrarPagamento;
	private BotaoArredondado btnNovoPagamento;
	private BotaoArredondado btnConfirmarPagamento;
	private BotaoArredondado btnMarcarEmAtraso;

	public PnlPagamentos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 760));

		JLabel lblTitulo = new JLabel("Pagamentos");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Registro manual de pagamentos feitos fora do sistema.");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);

		JPanel pnlAviso = new JPanel();
		pnlAviso.setBackground(new Color(255, 248, 225));
		pnlAviso.setBorder(new LineBorder(new Color(240, 214, 140), 1, true));
		pnlAviso.setBounds(26, 82, 996, 36);
		pnlAviso.setLayout(null);
		this.add(pnlAviso);
		JLabel lblAviso = new JLabel("O sistema não processa Pix, cartão ou boleto: registre aqui só depois da confirmação externa.");
		lblAviso.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblAviso.setForeground(new Color(120, 80, 0));
		lblAviso.setBounds(12, 8, 970, 20);
		pnlAviso.add(lblAviso);

		Cartao cardTabela = new Cartao();
		cardTabela.setLayout(null);
		cardTabela.setBounds(26, 130, 692, 606);
		this.add(cardTabela);

		txtBusca = new CampoTexto();
		txtBusca.setDica("Buscar...");
		txtBusca.setBounds(16, 14, 230, 32);
		cardTabela.add(txtBusca);

		cmbFiltro = new JComboBox<String>();
		cmbFiltro.setModel(new DefaultComboBoxModel<String>(new String[] {"Todos", "Pendente", "Confirmado", "Em atraso"}));
		cmbFiltro.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbFiltro.setBackground(Color.WHITE);
		cmbFiltro.setBounds(256, 14, 170, 32);
		cardTabela.add(cmbFiltro);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new LineBorder(new Color(214, 220, 229)));
		scrollPane.setBounds(16, 58, 660, 508);
		cardTabela.add(scrollPane);

		table = new TabelaPadrao();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"1", "João Pedro Almeida", "Assinatura #1", "150,00", "15/10/2026", "Pix", "Confirmado", "Marcos Vinícius"},
				{"2", "Carlos Eduardo Reis", "Assinatura #2", "80,00", "01/09/2026", "Cartão", "Confirmado", "Marcos Vinícius"},
				{"3", "Lucas Mendes", "Assinatura #3", "210,00", "20/09/2026", "Dinheiro", "Confirmado", "Marcos Vinícius"},
				{"4", "Pedro Henrique Lima", "Assinatura #4", "80,00", "10/10/2026", "Pix", "Pendente", "Marcos Vinícius"},
				{"5", "João Pedro Almeida", "Atendimento #5", "30,00", "20/10/2026", "Dinheiro", "Confirmado", "Marcos Vinícius"},
				{"6", "Carlos Eduardo Reis", "Assinatura #2", "80,00", "01/10/2026", "Boleto", "Em atraso", "Marcos Vinícius"},
				{"7", "Carlos Eduardo Reis", "Atendimento #7", "45,00", "03/11/2026", "Pix", "Pendente", "Marcos Vinícius"},
			},
			new String[] {"ID", "Cliente", "Vínculo", "Valor (R$)", "Data", "Forma", "Situação", "Registrado por"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false, false, false, false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(48);
		table.getColumnModel().getColumn(1).setPreferredWidth(158);
		table.getColumnModel().getColumn(2).setPreferredWidth(123);
		table.getColumnModel().getColumn(3).setPreferredWidth(108);
		table.getColumnModel().getColumn(4).setPreferredWidth(95);
		table.getColumnModel().getColumn(5).setPreferredWidth(80);
		table.getColumnModel().getColumn(6).setPreferredWidth(106);
		table.getColumnModel().getColumn(7).setMinWidth(0);
		table.getColumnModel().getColumn(7).setPreferredWidth(0);
		table.getColumnModel().getColumn(7).setMaxWidth(0);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 576, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 130, 290, 606);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Registrar pagamento");
		lblFormTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblFormTitulo.setForeground(new Color(30, 41, 59));
		lblFormTitulo.setBounds(16, 12, 250, 22);
		cardForm.add(lblFormTitulo);
		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCliente.setForeground(new Color(100, 116, 139));
		lblCliente.setBounds(16, 46, 258, 16);
		cardForm.add(lblCliente);
		cmbCliente = new JComboBox<String>();
		cmbCliente.setName("Cliente");
		cmbCliente.setModel(new DefaultComboBoxModel<String>(new String[] {"João Pedro Almeida", "Carlos Eduardo Reis", "Lucas Mendes", "André Souza", "Pedro Henrique Lima"}));
		cmbCliente.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbCliente.setBackground(Color.WHITE);
		cmbCliente.setBounds(16, 63, 258, 30);
		cardForm.add(cmbCliente);

		JLabel lblAssinaturaOuAtendimento = new JLabel("Assinatura ou atendimento");
		lblAssinaturaOuAtendimento.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblAssinaturaOuAtendimento.setForeground(new Color(100, 116, 139));
		lblAssinaturaOuAtendimento.setBounds(16, 99, 258, 16);
		cardForm.add(lblAssinaturaOuAtendimento);
		txtAssinaturaOuAtendimento = new CampoTexto();
		txtAssinaturaOuAtendimento.setName("Assinatura ou atendimento");
		txtAssinaturaOuAtendimento.setDica("Ex.: Assinatura #1");
		txtAssinaturaOuAtendimento.setBounds(16, 116, 258, 30);
		cardForm.add(txtAssinaturaOuAtendimento);

		JLabel lblValorR = new JLabel("Valor (R$)");
		lblValorR.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblValorR.setForeground(new Color(100, 116, 139));
		lblValorR.setBounds(16, 152, 258, 16);
		cardForm.add(lblValorR);
		txtValorR = new CampoTexto();
		txtValorR.setName("Valor (R$)");
		txtValorR.setDica("0,00");
		txtValorR.setBounds(16, 169, 258, 30);
		cardForm.add(txtValorR);

		JLabel lblDataDoPagamento = new JLabel("Data do pagamento");
		lblDataDoPagamento.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblDataDoPagamento.setForeground(new Color(100, 116, 139));
		lblDataDoPagamento.setBounds(16, 205, 258, 16);
		cardForm.add(lblDataDoPagamento);
		txtDataDoPagamento = new CampoTexto();
		txtDataDoPagamento.setName("Data do pagamento");
		txtDataDoPagamento.setDica("dd/mm/aaaa");
		txtDataDoPagamento.setBounds(16, 222, 258, 30);
		cardForm.add(txtDataDoPagamento);

		JLabel lblFormaDePagamento = new JLabel("Forma de pagamento");
		lblFormaDePagamento.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblFormaDePagamento.setForeground(new Color(100, 116, 139));
		lblFormaDePagamento.setBounds(16, 258, 258, 16);
		cardForm.add(lblFormaDePagamento);
		cmbFormaDePagamento = new JComboBox<String>();
		cmbFormaDePagamento.setName("Forma de pagamento");
		cmbFormaDePagamento.setModel(new DefaultComboBoxModel<String>(new String[] {"Pix", "Cartão", "Dinheiro", "Boleto"}));
		cmbFormaDePagamento.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbFormaDePagamento.setBackground(Color.WHITE);
		cmbFormaDePagamento.setBounds(16, 275, 258, 30);
		cardForm.add(cmbFormaDePagamento);

		JLabel lblSituacao = new JLabel("Situação");
		lblSituacao.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSituacao.setForeground(new Color(100, 116, 139));
		lblSituacao.setBounds(16, 311, 258, 16);
		cardForm.add(lblSituacao);
		cmbSituacao = new JComboBox<String>();
		cmbSituacao.setName("Situação");
		cmbSituacao.setModel(new DefaultComboBoxModel<String>(new String[] {"Pendente", "Confirmado", "Em atraso"}));
		cmbSituacao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbSituacao.setBackground(Color.WHITE);
		cmbSituacao.setBounds(16, 328, 258, 30);
		cardForm.add(cmbSituacao);

		JLabel lblRegistradoPor = new JLabel("Registrado por");
		lblRegistradoPor.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblRegistradoPor.setForeground(new Color(100, 116, 139));
		lblRegistradoPor.setBounds(16, 364, 258, 16);
		cardForm.add(lblRegistradoPor);
		txtRegistradoPor = new CampoTexto();
		txtRegistradoPor.setName("Registrado por");
		txtRegistradoPor.setEditable(false);
		txtRegistradoPor.setBackground(new Color(240, 243, 247));
		txtRegistradoPor.setBounds(16, 381, 258, 30);
		cardForm.add(txtRegistradoPor);

		btnRegistrarPagamento = new BotaoArredondado("Registrar pagamento");
		btnRegistrarPagamento.setBackground(new Color(0, 120, 215));
		btnRegistrarPagamento.setBounds(16, 430, 258, 36);
		cardForm.add(btnRegistrarPagamento);

		btnNovoPagamento = new BotaoArredondado("Novo pagamento");
		btnNovoPagamento.setBackground(new Color(100, 116, 139));
		btnNovoPagamento.setBounds(16, 472, 258, 36);
		cardForm.add(btnNovoPagamento);

		btnConfirmarPagamento = new BotaoArredondado("Confirmar pagamento");
		btnConfirmarPagamento.setBackground(new Color(22, 128, 61));
		btnConfirmarPagamento.setBounds(16, 514, 258, 36);
		cardForm.add(btnConfirmarPagamento);

		btnMarcarEmAtraso = new BotaoArredondado("Marcar em atraso");
		btnMarcarEmAtraso.setBackground(new Color(180, 83, 9));
		btnMarcarEmAtraso.setBounds(16, 556, 258, 36);
		cardForm.add(btnMarcarEmAtraso);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, cmbFiltro, 6);
		ctrl.campo(cmbCliente, 1);
		ctrl.campo(txtAssinaturaOuAtendimento, 2);
		ctrl.campo(txtValorR, 3);
		ctrl.campo(txtDataDoPagamento, 4);
		ctrl.campo(cmbFormaDePagamento, 5);
		ctrl.campo(cmbSituacao, 6);
		ctrl.campoLeitura(txtRegistradoPor, 7);
		ctrl.botaoSalvar(btnRegistrarPagamento);
		ctrl.botaoNovo(btnNovoPagamento);
		ctrl.acao(btnConfirmarPagamento, 6, "Confirmado", "Pendente", "Em atraso");
		ctrl.acao(btnMarcarEmAtraso, 6, "Em atraso", "Pendente");
		ctrl.padrao(7, DadosExemplo.GERENTE_LOGADO);
		ctrl.regra(Regras.todas(Regras.numeros(3), Regras.datas(4)));
	}
}
