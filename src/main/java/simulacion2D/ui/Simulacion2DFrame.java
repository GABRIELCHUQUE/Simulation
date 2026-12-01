package simulacion2D.ui;

import Mundo.Fisico.World;
import simulacion2D.control.SimulationController;
import simulacion2D.view.WorldPanel;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Objects;

/** Ventana principal de la simulación ecológica en vista cenital. */
@SuppressWarnings("serial")
public final class Simulacion2DFrame extends JFrame {
    private final SimulationController controller;
    private final WorldPanel worldPanel;
    private final ControlPanel controlPanel;
    private final JLabel inspectionLabel;

    public Simulacion2DFrame(World world) {
        super("Simulación ecológica 2D — vista cenital");
        Objects.requireNonNull(world, "world no puede ser null");

        this.controller = new SimulationController(world);
        this.worldPanel = new WorldPanel(world);
        this.controlPanel = new ControlPanel(controller, world, worldPanel);
        this.inspectionLabel = new JLabel(
                "Haz clic sobre una casilla para inspeccionar terreno, humedad, planta y organismo.");

        buildWindow();
        connectEvents();
    }

    private void buildWindow() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(6, 6));

        JScrollPane scrollPane = new JScrollPane(worldPanel);
        scrollPane.getViewport().setBackground(new Color(34, 40, 43));
        scrollPane.setPreferredSize(new Dimension(1080, 650));

        inspectionLabel.setBorder(BorderFactory.createEmptyBorder(7, 10, 7, 10));
        inspectionLabel.setHorizontalAlignment(SwingConstants.LEFT);

        add(controlPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(inspectionLabel, BorderLayout.SOUTH);

        setSize(1180, 820);
        setLocationRelativeTo(null);
    }

    private void connectEvents() {
        worldPanel.setSelectionListener(inspectionLabel::setText);
        controller.setUpdateListener(() -> {
            worldPanel.repaint();
            controlPanel.refreshStats();
        });
        controller.setErrorListener(exception -> {
            inspectionLabel.setText("La simulación se pausó por un error: " + exception.getMessage());
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                controller.shutdown();
            }
        });
    }
}
