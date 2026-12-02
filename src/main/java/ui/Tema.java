package ui;

import java.awt.Color;
import java.awt.Font;

/** Paleta e fontes usadas pelos componentes visuais (nas telas, as cores aparecem explícitas para o WindowBuilder). */
public final class Tema {
	private Tema() {}

	public static final Color SIDEBAR = new Color(30, 41, 59);
	public static final Color SIDEBAR_HOVER = new Color(51, 65, 85);
	public static final Color ACENTO = new Color(0, 120, 215);
	public static final Color FUNDO = new Color(243, 245, 249);
	public static final Color TEXTO = new Color(30, 41, 59);
	public static final Color TEXTO_SUAVE = new Color(100, 116, 139);
	public static final Color BORDA = new Color(214, 220, 229);
	public static final Color SUCESSO = new Color(22, 128, 61);
	public static final Color ALERTA = new Color(180, 83, 9);
	public static final Color PERIGO = new Color(185, 28, 28);

	public static final Font FONTE = new Font("Segoe UI", Font.PLAIN, 13);
	public static final Font FONTE_NEGRITO = new Font("Segoe UI", Font.BOLD, 13);
}
