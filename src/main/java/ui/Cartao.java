package ui;

import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

/** Painel branco com borda fina. Use layout absoluto (null) para posicionar os componentes dentro dele. */
public class Cartao extends JPanel {
	private static final long serialVersionUID = 1L;

	public Cartao() {
		setBackground(Color.WHITE);
		setBorder(new LineBorder(Tema.BORDA, 1, true));
	}
}
