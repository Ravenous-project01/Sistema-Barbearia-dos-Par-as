package ui;

import java.awt.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

/**
 * Tabela com cabeçalho escuro, linhas alternadas e cor automática nas células de situação
 * (Ativo, Pendente, Cancelado...). Defina o modelo normalmente com setModel(...).
 */
public class TabelaPadrao extends JTable {
	private static final long serialVersionUID = 1L;

	private static final Set<String> VERDES = new HashSet<String>(Arrays.asList(
			"Ativo", "Ativa", "Confirmado", "Concluído", "Realizado"));
	private static final Set<String> AMARELOS = new HashSet<String>(Arrays.asList(
			"Pendente", "Solicitado", "Em andamento"));
	private static final Set<String> VERMELHOS = new HashSet<String>(Arrays.asList(
			"Inativo", "Cancelado", "Cancelada", "Vencida", "Em atraso", "Não compareceu"));

	public TabelaPadrao() {
		setFont(Tema.FONTE);
		setRowHeight(30);
		setShowVerticalLines(false);
		setGridColor(new Color(235, 239, 244));
		setSelectionBackground(new Color(214, 232, 250));
		setSelectionForeground(Tema.TEXTO);
		setFillsViewportHeight(true);
		setIntercellSpacing(new Dimension(0, 1));
		getTableHeader().setReorderingAllowed(false);
		getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;
			@Override
			public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
				JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, false, false, r, c);
				l.setBackground(Tema.SIDEBAR);
				l.setForeground(Color.WHITE);
				l.setFont(Tema.FONTE_NEGRITO);
				l.setBorder(new EmptyBorder(0, 8, 0, 8));
				l.setPreferredSize(new Dimension(l.getPreferredSize().width, 34));
				return l;
			}
		});
		setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;
			@Override
			public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
				JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, s, false, r, c);
				l.setBorder(new EmptyBorder(0, 8, 0, 8));
				String x = v == null ? "" : v.toString();
				l.setFont(Tema.FONTE);
				l.setForeground(Tema.TEXTO);
				if (VERDES.contains(x)) { l.setForeground(Tema.SUCESSO); l.setFont(Tema.FONTE_NEGRITO); }
				else if (AMARELOS.contains(x)) { l.setForeground(Tema.ALERTA); l.setFont(Tema.FONTE_NEGRITO); }
				else if (VERMELHOS.contains(x)) { l.setForeground(Tema.PERIGO); l.setFont(Tema.FONTE_NEGRITO); }
				return l;
			}
		});
	}

	@Override
	public Component prepareRenderer(TableCellRenderer r, int row, int col) {
		Component c = super.prepareRenderer(r, row, col);
		if (!isRowSelected(row)) c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(247, 249, 252));
		return c;
	}
}
