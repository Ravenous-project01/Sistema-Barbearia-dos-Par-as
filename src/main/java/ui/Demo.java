package ui;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Abre as áreas para visualizar o design sem passar pelo login. Uso: Demo [cliente|barbeiro|gerente|todos] */
public class Demo {
	public static void main(String[] args) {
		final String quem = args.length > 0 ? args[0].toLowerCase() : "todos";
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); } catch (Exception e) { /* padrão */ }
				if (quem.equals("cliente") || quem.equals("todos")) new JanelaCliente.AreaCliente().setVisible(true);
				if (quem.equals("barbeiro") || quem.equals("todos")) new JanelaBarbeiro.AreaBarbeiro().setVisible(true);
				if (quem.equals("gerente") || quem.equals("todos")) new JanelaGerente.AreaGerente().setVisible(true);
			}
		});
	}
}
