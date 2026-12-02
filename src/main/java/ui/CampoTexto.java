package ui;

import java.awt.*;
import javax.swing.JTextField;
import javax.swing.border.*;

/** Campo de texto com borda arredondada e dica (placeholder) na propriedade "dica". */
public class CampoTexto extends JTextField {
	private static final long serialVersionUID = 1L;
	private String dica;

	public CampoTexto() {
		setFont(Tema.FONTE);
		setForeground(Tema.TEXTO);
		setBorder(new CompoundBorder(new LineBorder(Tema.BORDA, 1, true), new EmptyBorder(6, 8, 6, 8)));
	}

	public String getDica() {
		return dica;
	}

	public void setDica(String dica) {
		this.dica = dica;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (dica != null && getText().isEmpty() && !isFocusOwner()) {
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
			g2.setColor(new Color(160, 170, 185));
			g2.setFont(getFont());
			FontMetrics fm = g2.getFontMetrics();
			g2.drawString(dica, getInsets().left, (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
			g2.dispose();
		}
	}
}
