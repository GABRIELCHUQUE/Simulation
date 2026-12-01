package simulacion2D.view;

import Mundo.Fisico.Terrain;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Mundo.Fisico.WorldMap;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;
import java.util.function.Consumer;

/** Renderiza el WorldMap en vista cenital, leyendo directamente cada Tile. */
@SuppressWarnings("serial")
public final class WorldPanel extends JPanel {
    private static final Color EARTH_BASE = new Color(119, 151, 83);
    private static final Color EARTH_MOIST = new Color(47, 105, 62);
    private static final Color WATER_BASE = new Color(63, 145, 190);
    private static final Color GRID_COLOR = new Color(27, 45, 32, 95);
    private static final Color SELECTED_COLOR = new Color(255, 231, 92);

    private final World world;
    private int tileSize = 30;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private Consumer<String> selectionListener = message -> { };

    public WorldPanel(World world) {
        this.world = Objects.requireNonNull(world, "world no puede ser null");
        setOpaque(true);
        setBackground(new Color(34, 40, 43));
        setToolTipText("Haz clic en una casilla para inspeccionarla");
        updatePreferredSize();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                inspectAt(event.getX(), event.getY());
            }
        });
    }

    public void setSelectionListener(Consumer<String> listener) {
        this.selectionListener = listener != null ? listener : message -> { };
    }

    public void zoomIn() {
        setTileSize(tileSize + 4);
    }

    public void zoomOut() {
        setTileSize(tileSize - 4);
    }

    public void setTileSize(int newSize) {
        tileSize = Math.max(14, Math.min(64, newSize));
        updatePreferredSize();
        revalidate();
        repaint();
    }

    public int getTileSize() {
        return tileSize;
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g = (Graphics2D) graphics.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            WorldMap map = world.getMap();

            for (int row = 0; row < map.getRows(); row++) {
                for (int col = 0; col < map.getCols(); col++) {
                    Tile tile = map.getTile(row, col);
                    int x = col * tileSize;
                    int y = row * tileSize;
                    drawTile(g, tile, x, y);
                }
            }
            // La iluminación del mapa sigue el ciclo día/noche del motor.
            if (!world.hasLight()) {
                g.setColor(new Color(9, 17, 35, 78));
                g.fillRect(0, 0, map.getCols() * tileSize, map.getRows() * tileSize);
            }
        } finally {
            g.dispose();
        }
    }

    private void drawTile(Graphics2D g, Tile tile, int x, int y) {
        g.setColor(terrainColor(tile));
        g.fillRect(x, y, tileSize, tileSize);

        // Plant se aloja en el suelo y Animal en la superficie: se dibujan ambas capas.
        if (tile.getSoil() != null) {
            drawPlant(g, tile.getSoil(), x, y);
        }

        Object surface = tile.getSurface();
        if (surface instanceof Animal) {
            drawAnimal(g, (Animal) surface, x, y);
        } else if (surface instanceof Lifeform) {
            drawOtherLifeform(g, x, y);
        } else if (surface != null) {
            drawOtherSurface(g, x, y);
        }

        g.setColor(GRID_COLOR);
        g.setStroke(new BasicStroke(1f));
        g.drawRect(x, y, tileSize, tileSize);

        if (tile.getRow() == selectedRow && tile.getCol() == selectedCol) {
            g.setColor(SELECTED_COLOR);
            g.setStroke(new BasicStroke(3f));
            g.drawRect(x + 2, y + 2, tileSize - 4, tileSize - 4);
        }
    }

    private Color terrainColor(Tile tile) {
        Terrain terrain = tile.getTypeofTerrain();
        if (terrain != null && terrain.isWater()) {
            return WATER_BASE;
        }

        double humidity = Math.max(0.0, Math.min(100.0, tile.getHumidityLv())) / 100.0;
        return blend(EARTH_BASE, EARTH_MOIST, humidity * 0.72);
    }

    private Color blend(Color first, Color second, double amount) {
        double ratio = Math.max(0.0, Math.min(1.0, amount));
        int red = (int) (first.getRed() * (1.0 - ratio) + second.getRed() * ratio);
        int green = (int) (first.getGreen() * (1.0 - ratio) + second.getGreen() * ratio);
        int blue = (int) (first.getBlue() * (1.0 - ratio) + second.getBlue() * ratio);
        return new Color(red, green, blue);
    }

    private void drawPlant(Graphics2D g, Plant plant, int x, int y) {
        double biomassRatio = Math.max(0.15, Math.min(1.0,
                plant.getBiomass().amount() / Math.max(1.0, plant.getGen(Organismos.Componentes.Genetica.Gen.MAX_BIOMASS))));
        int diameter = Math.max(6, (int) (tileSize * 0.52 * biomassRatio));
        int centerX = x + tileSize / 2;
        int centerY = y + tileSize / 2;
        int offset = Math.max(2, diameter / 4);

        if (plant.isDead()) {
            g.setColor(new Color(90, 70, 48));
            g.fillOval(centerX - diameter / 2, centerY - diameter / 3, diameter, diameter * 2 / 3);
            return;
        }
        g.setColor(new Color(24, 82, 43));
        g.fillRect(centerX - 1, centerY, 3, Math.max(3, diameter / 3));
        g.setColor(new Color(28, 111, 54));
        g.fillOval(centerX - diameter / 2, centerY - diameter / 3, diameter, diameter * 2 / 3);
        g.setColor(new Color(72, 156, 75));
        g.fillOval(centerX - diameter / 2 - offset, centerY - diameter / 4, diameter / 2, diameter / 2);
        g.fillOval(centerX + offset / 2, centerY - diameter / 4, diameter / 2, diameter / 2);
    }

    private void drawAnimal(Graphics2D g, Animal animal, int x, int y) {
        String type = animal.toString();
        Color color;
        if (animal.isDead()) {
            color = new Color(100, 100, 100);
        } else if ("C".equals(type)) {
            color = new Color(185, 87, 57);
        } else if ("O".equals(type)) {
            color = new Color(128, 91, 163);
        } else {
            color = new Color(218, 177, 73);
        }

        int diameter = Math.max(10, (int) (tileSize * 0.62));
        int centerX = x + tileSize / 2;
        int centerY = y + tileSize / 2;
        int left = centerX - diameter / 2;
        int top = centerY - diameter / 2;

        g.setColor(new Color(25, 34, 28, 180));
        g.fillOval(left + 1, top + 2, diameter, diameter);
        g.setColor(color);
        g.fillOval(left, top, diameter, diameter);
        g.setColor(new Color(42, 36, 28));
        g.fillOval(centerX - diameter / 5, centerY - diameter / 7, 3, 3);
        g.fillOval(centerX + diameter / 7, centerY - diameter / 7, 3, 3);

        if (tileSize >= 23) {
            g.setColor(Color.WHITE);
            g.setFont(getFont().deriveFont(Font.BOLD, Math.max(9f, tileSize * 0.30f)));
            drawCentered(g, type, centerX, y + tileSize - 3);
        }
    }

    private void drawOtherLifeform(Graphics2D g, int x, int y) {
        int diameter = Math.max(8, tileSize / 2);
        g.setColor(new Color(235, 235, 235));
        g.fillOval(x + (tileSize - diameter) / 2, y + (tileSize - diameter) / 2,
                diameter, diameter);
    }

    private void drawOtherSurface(Graphics2D g, int x, int y) {
        int size = Math.max(6, tileSize / 3);
        g.setColor(new Color(75, 65, 58));
        g.fillRoundRect(x + (tileSize - size) / 2, y + (tileSize - size) / 2,
                size, size, 4, 4);
    }

    private void drawCentered(Graphics2D g, String text, int centerX, int baselineY) {
        FontMetrics metrics = g.getFontMetrics();
        g.drawString(text, centerX - metrics.stringWidth(text) / 2, baselineY);
    }

    private void inspectAt(int x, int y) {
        int col = x / tileSize;
        int row = y / tileSize;
        WorldMap map = world.getMap();
        if (!map.exists(row, col)) {
            return;
        }

        selectedRow = row;
        selectedCol = col;
        Tile tile = map.getTile(row, col);
        selectionListener.accept(describeTile(tile));
        repaint();
    }

    private String describeTile(Tile tile) {
        String terrain = tile.getTypeofTerrain() == null
                ? "Desconocido" : tile.getTypeofTerrain().name();
        String plantDescription = tile.getSoil() == null
                ? "ninguna" : "Planta (" + tile.getSoil().getStatus() + ")";

        Object surface = tile.getSurface();
        String surfaceDescription;
        if (surface == null) {
            surfaceDescription = "vacía";
        } else if (surface instanceof Animal animal) {
            surfaceDescription = surface.getClass().getSimpleName() + " (" + animal.getStatus() + ")";
            if (animal.getLastDecision() != null) {
                surfaceDescription += " | Utility AI: " + animal.getLastDecision().selectedStimulus()
                        + " = " + animal.getLastDecision().selectedWeight()
                        + " | Pesos: " + animal.getLastDecision().weights();
            }
        } else if (surface instanceof Lifeform) {
            Lifeform lifeform = (Lifeform) surface;
            surfaceDescription = surface.getClass().getSimpleName() + " (" + lifeform.getStatus() + ")";
        } else {
            surfaceDescription = surface.getClass().getSimpleName();
        }

        return String.format("Casilla [%d, %d]  |  Terreno: %s  |  Humedad: %.1f  |  Suelo: %s  |  Superficie: %s",
                tile.getRow(), tile.getCol(), terrain, tile.getHumidityLv(),
                plantDescription, surfaceDescription);
    }

    private void updatePreferredSize() {
        WorldMap map = world.getMap();
        setPreferredSize(new Dimension(map.getCols() * tileSize + 1,
                map.getRows() * tileSize + 1));
    }
}
