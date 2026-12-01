package simulacion2D;

import Mundo.Fisico.World;
import Mundo.Configuracion.InitPopsService;
import simulacion2D.ui.Simulacion2DFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Punto de entrada independiente para la visualización 2D. */
public final class Simulacion2DApp {
    private static final int DEFAULT_ROWS = 40;
    private static final int DEFAULT_COLS = 60;

    private Simulacion2DApp() {
    }

    public static void main(String[] args) {
        final int rows = readDimension(args, 0, DEFAULT_ROWS);
        final int cols = readDimension(args, 1, DEFAULT_COLS);

        SwingUtilities.invokeLater(() -> {
            configureLookAndFeel();

            // Cada ejecución inicia un mundo limpio, incluso si la app se relanza en la misma JVM.
            World world = World.resetWorld(rows, cols);
            new InitPopsService().populateDefault(world);
            Simulacion2DFrame frame = new Simulacion2DFrame(world);
            frame.setVisible(true);
        });
    }

    private static int readDimension(String[] args, int index, int fallback) {
        if (args == null || args.length <= index) {
            return fallback;
        }

        try {
            int value = Integer.parseInt(args[index]);
            return value > 0 ? Math.min(value, 250) : fallback;
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }

    private static void configureLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Swing conserva su Look & Feel predeterminado si el sistema no está disponible.
        }
    }
}
