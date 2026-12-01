package simulacion2D.ui;

import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;
import simulacion2D.control.SimulationController;
import simulacion2D.view.WorldPanel;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Color;
import java.util.Set;

/** Controles de ejecución, velocidad, zoom y resumen de población. */
@SuppressWarnings("serial")
public final class ControlPanel extends JPanel {
    private final SimulationController controller;
    private final World world;
    private final WorldPanel worldPanel;

    private final JButton startButton = new JButton("Iniciar");
    private final JButton pauseButton = new JButton("Pausar");
    private final JButton stepButton = new JButton("Avanzar paso");
    private final JLabel speedLabel = new JLabel("3 turnos/s");
    private final JLabel statsLabel = new JLabel();
    private final JLabel eventLabel = new JLabel("Último evento: ninguno");

    public ControlPanel(SimulationController controller, World world, WorldPanel worldPanel) {
        this.controller = controller;
        this.world = world;
        this.worldPanel = worldPanel;

        setLayout(new java.awt.BorderLayout(4, 4));
        setBackground(new Color(242, 245, 239));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 5));
        buttons.setOpaque(false);
        buttons.add(startButton);
        buttons.add(pauseButton);
        buttons.add(stepButton);

        JButton zoomOutButton = new JButton("Zoom −");
        JButton zoomInButton = new JButton("Zoom +");
        buttons.add(zoomOutButton);
        buttons.add(zoomInButton);

        JSlider speedSlider = new JSlider(1, 20, 3);
        speedSlider.setToolTipText("Turnos por segundo (aproximado)");
        speedSlider.setPreferredSize(new java.awt.Dimension(130, 28));
        buttons.add(new JLabel("Velocidad:"));
        buttons.add(speedSlider);
        buttons.add(speedLabel);

        JPanel lower = new JPanel(new java.awt.BorderLayout(4, 2));
        lower.setOpaque(false);
        lower.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 5, 8));
        statsLabel.setFont(statsLabel.getFont().deriveFont(Font.BOLD, 11f));
        eventLabel.setFont(eventLabel.getFont().deriveFont(11f));
        lower.add(statsLabel, java.awt.BorderLayout.NORTH);

        JPanel eventAndLegend = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        eventAndLegend.setOpaque(false);
        eventAndLegend.add(eventLabel);
        eventAndLegend.add(new JLabel("   Leyenda: "));
        eventAndLegend.add(new JLabel("<html><font color='#1c7a38'>●</font> Planta</html>"));
        eventAndLegend.add(new JLabel("<html><font color='#dab149'>●</font> Herbívoro</html>"));
        eventAndLegend.add(new JLabel("<html><font color='#805ba3'>●</font> Omnívoro</html>"));
        eventAndLegend.add(new JLabel("<html><font color='#b95739'>●</font> Carnívoro</html>"));
        eventAndLegend.add(new JLabel("<html><font color='#3f91be'>●</font> Agua</html>"));
        lower.add(eventAndLegend, java.awt.BorderLayout.SOUTH);

        add(buttons, java.awt.BorderLayout.NORTH);
        add(lower, java.awt.BorderLayout.SOUTH);

        startButton.addActionListener(event -> controller.start());
        pauseButton.addActionListener(event -> controller.pause());
        stepButton.addActionListener(event -> controller.step());
        zoomOutButton.addActionListener(event -> worldPanel.zoomOut());
        zoomInButton.addActionListener(event -> worldPanel.zoomIn());
        speedSlider.addChangeListener(event -> {
            int turnsPerSecond = speedSlider.getValue();
            controller.setDelayMillis(Math.max(40, 1000 / turnsPerSecond));
            speedLabel.setText(turnsPerSecond + " turnos/s");
        });

        refreshStats();
        refreshButtons();
    }

    public void refreshStats() {
        String lightState = world.hasLight() ? "Día" : "Noche";
        statsLabel.setText(String.format(
                "<html>Turno: %d | Vivos: %d (Plantas: %d, Herbívoros: %d, Omnívoros: %d, Carnívoros: %d) | Cadáveres: %d"
                        + "<br>Nacimientos: animales %d / plantas %d | Muertes: animales %d / plantas %d | Cacerías exitosas: %d"
                        + "<br>Terreno: tierra %d / agua %d | Desplazamientos: %d | Luz: %d (%s) | Humedad media: %.1f</html>",
                controller.getTurnCount(), world.getLivingPopulation(), world.getPlantCount(),
                world.getHerbivoreCount(), world.getOmnivoreCount(), world.getCarnivoreCount(),
                world.getCorpseCount(), world.getAnimalBirthCount(), world.getPlantBirthCount(),
                world.getAnimalDeathCount(), world.getPlantDeathCount(), world.getKillCount(),
                world.getLandTiles(), world.getWaterTiles(), world.getMovementCount(),
                world.getLightLv(), lightState, world.getHumidityLv()));
        eventLabel.setText("Último evento: " + (world.getRecentEvents().isEmpty()
                ? "ninguno" : world.getRecentEvents().get(0)));
        refreshButtons();
    }

    private void refreshButtons() {
        boolean running = controller.isRunning();
        startButton.setEnabled(!running);
        pauseButton.setEnabled(running);
    }
}
