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

/** Serviços de cada plano. Desenho editável no WindowBuilder; a lógica de cadastro fica no ControladorCrud (método configurar). */
public class PnlPlanoServicos extends JPanel {
	private static final long serialVersionUID = 1L;
	private CampoTexto txtBusca;
	private TabelaPadrao table;
	private JLabel lblStatus;
	private ControladorCrud ctrl;
	private JComboBox<String> cmbPlano;
	private JComboBox<String> cmbServico;
	private CampoTexto txtLimiteDeUso;
	private BotaoArredondado btnAdicionarAoPlano;
	private BotaoArredondado btnNovoVinculo;

	public PnlPlanoServicos() {
		setBackground(new Color(243, 245, 249));
		setLayout(null);
		setPreferredSize(new java.awt.Dimension(1048, 730));

		JLabel lblTitulo = new JLabel("Serviços de cada plano");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setBounds(26, 18, 700, 32);
		this.add(lblTitulo);
		JLabel lblSubtitulo = new JLabel("Define quais serviços cada plano inclui e o limite de uso (Plano_Serviço).");
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblSubtitulo.setForeground(new Color(100, 116, 139));
		lblSubtitulo.setBounds(26, 52, 900, 20);
		this.add(lblSubtitulo);

		Cartao cardTabela = new Cartao();
		cardTabela.setLayout(null);
		cardTabela.setBounds(26, 86, 692, 620);
		this.add(cardTabela);

		txtBusca = new CampoTexto();
		txtBusca.setDica("Buscar...");
		txtBusca.setBounds(16, 14, 230, 32);
		cardTabela.add(txtBusca);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new LineBorder(new Color(214, 220, 229)));
		scrollPane.setBounds(16, 58, 660, 522);
		cardTabela.add(scrollPane);

		table = new TabelaPadrao();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"Plano Básico", "Corte masculino", "2"},
				{"Plano Premium", "Corte masculino", "Ilimitado"},
				{"Plano Premium", "Barba", "4"},
				{"Plano Premium", "Sobrancelha", "2"},
				{"Plano Trimestral", "Corte masculino", "6"},
				{"Plano Trimestral", "Barba", "3"},
			},
			new String[] {"Plano", "Serviço", "Limite de uso"}
		) {
			private static final long serialVersionUID = 1L;
			boolean[] columnEditables = new boolean[] {false, false, false};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setPreferredWidth(137);
		table.getColumnModel().getColumn(1).setPreferredWidth(130);
		table.getColumnModel().getColumn(2).setPreferredWidth(133);
		scrollPane.setViewportView(table);

		lblStatus = new JLabel(" ");
		lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblStatus.setBounds(16, 590, 660, 20);
		cardTabela.add(lblStatus);

		Cartao cardForm = new Cartao();
		cardForm.setLayout(null);
		cardForm.setBounds(732, 86, 290, 620);
		this.add(cardForm);

		JLabel lblFormTitulo = new JLabel("Serviço no plano");
		lblFormTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblFormTitulo.setForeground(new Color(30, 41, 59));
		lblFormTitulo.setBounds(16, 12, 250, 22);
		cardForm.add(lblFormTitulo);
		JLabel lblPlano = new JLabel("Plano");
		lblPlano.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblPlano.setForeground(new Color(100, 116, 139));
		lblPlano.setBounds(16, 46, 258, 16);
		cardForm.add(lblPlano);
		cmbPlano = new JComboBox<String>();
		cmbPlano.setName("Plano");
		cmbPlano.setModel(new DefaultComboBoxModel<String>(new String[] {"Plano Básico", "Plano Premium", "Plano Trimestral"}));
		cmbPlano.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbPlano.setBackground(Color.WHITE);
		cmbPlano.setBounds(16, 63, 258, 30);
		cardForm.add(cmbPlano);

		JLabel lblServico = new JLabel("Serviço");
		lblServico.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblServico.setForeground(new Color(100, 116, 139));
		lblServico.setBounds(16, 108, 258, 16);
		cardForm.add(lblServico);
		cmbServico = new JComboBox<String>();
		cmbServico.setName("Serviço");
		cmbServico.setModel(new DefaultComboBoxModel<String>(new String[] {"Corte masculino", "Barba", "Corte + Barba", "Sobrancelha", "Pigmentação", "Hidratação capilar"}));
		cmbServico.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		cmbServico.setBackground(Color.WHITE);
		cmbServico.setBounds(16, 125, 258, 30);
		cardForm.add(cmbServico);

		JLabel lblLimiteDeUso = new JLabel("Limite de uso");
		lblLimiteDeUso.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblLimiteDeUso.setForeground(new Color(100, 116, 139));
		lblLimiteDeUso.setBounds(16, 170, 258, 16);
		cardForm.add(lblLimiteDeUso);
		txtLimiteDeUso = new CampoTexto();
		txtLimiteDeUso.setName("Limite de uso");
		txtLimiteDeUso.setDica("Número ou Ilimitado");
		txtLimiteDeUso.setBounds(16, 187, 258, 30);
		cardForm.add(txtLimiteDeUso);

		btnAdicionarAoPlano = new BotaoArredondado("Adicionar ao plano");
		btnAdicionarAoPlano.setBackground(new Color(0, 120, 215));
		btnAdicionarAoPlano.setBounds(16, 528, 258, 36);
		cardForm.add(btnAdicionarAoPlano);

		btnNovoVinculo = new BotaoArredondado("Novo vínculo");
		btnNovoVinculo.setBackground(new Color(100, 116, 139));
		btnNovoVinculo.setBounds(16, 570, 258, 36);
		cardForm.add(btnNovoVinculo);


		configurar();
	}

	/** Liga tabela, campos e botões à lógica (fora do desenho). Troque pelos DAOs quando o banco existir. */
	private void configurar() {
		ctrl = new ControladorCrud(table, lblStatus);
		ctrl.busca(txtBusca, null, -1);
		ctrl.campo(cmbPlano, 0);
		ctrl.campo(cmbServico, 1);
		ctrl.campo(txtLimiteDeUso, 2);
		ctrl.botaoSalvar(btnAdicionarAoPlano);
		ctrl.botaoNovo(btnNovoVinculo);
	}
}
