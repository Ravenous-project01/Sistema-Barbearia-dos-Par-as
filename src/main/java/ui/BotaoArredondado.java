package ui;

import java.awt.*;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;

/** Botão arredondado. A cor é a propriedade "background" (editável no WindowBuilder). */
public class BotaoArredondado extends JButton {
	private static final long serialVersionUID = 1L;

	public BotaoArredondado() {
		this("Botão");
	}

	public BotaoArredondado(String texto) {
		super(texto);
		setFont(Tema.FONTE_NEGRITO);
		setForeground(Color.WHITE);
		setBackground(Tema.ACENTO);
		setContentAreaFilled(false);
		setOpaque(false);
		setFocusPainted(false);
		setBorder(new EmptyBorder(7, 16, 7, 16));
		setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		setRolloverEnabled(true);
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		Color c = isEnabled() ? getBackground() : new Color(190, 198, 210);
		if (getModel().isPressed()) c = c.darker();
		else if (getModel().isRollover() && isEnabled()) c = c.brighter();
		g2.setColor(c);
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
		g2.dispose();
		super.paintComponent(g);
	}
}
