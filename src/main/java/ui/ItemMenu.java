package ui;

import java.awt.*;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/** Botão do menu lateral. Use setAtivo(true) para destacar a seção atual. */
public class ItemMenu extends JButton {
	private static final long serialVersionUID = 1L;
	private boolean ativo;

	public ItemMenu() {
		this("Item");
	}

	public ItemMenu(String texto) {
		super(texto);
		setFont(Tema.FONTE_NEGRITO);
		setForeground(new Color(203, 213, 225));
		setHorizontalAlignment(SwingConstants.LEFT);
		setBorder(new EmptyBorder(11, 16, 11, 16));
		setContentAreaFilled(false);
		setFocusPainted(false);
		setOpaque(false);
		setRolloverEnabled(true);
		setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
		setForeground(ativo ? Color.WHITE : new Color(203, 213, 225));
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		if (ativo) {
			g2.setColor(Tema.ACENTO);
			g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
		} else if (getModel().isRollover()) {
			g2.setColor(Tema.SIDEBAR_HOVER);
			g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
		}
		g2.dispose();
		super.paintComponent(g);
	}
}
