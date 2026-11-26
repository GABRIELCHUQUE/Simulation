package Mundo.Fisico;

import java.util.ArrayList;
import java.util.List;

/** Encapsula la cuadrícula física, su generación y sus consultas espaciales. */
public class WorldMap {
    /// Atributos
    private final Tile[][] tiles;

    /// Constructor
    public WorldMap(int rows, int cols) {
        if (rows < 1 || cols < 1) throw new IllegalArgumentException("Dimensiones inválidas");
        this.tiles = new Tile[rows][cols];

        for (int row = 0; row < rows; row++)
            for (int col = 0; col < cols; col++)
                tiles[row][col] = new Tile(Terrain.EARTH, row, col);
    }

    /// Métodos de generación
    public void idk(int rows, int cols) {
        /*
        int total = rows * cols;
        int waterCount = total > 1 ? Math.max(1, total / SimulationParameters.World.WATER_TILES_DIVISOR) : 0;
        List<Tile> candidates = new ArrayList<>(total);
        for (Tile[] row : tiles) Collections.addAll(candidates, row);
        Collections.shuffle(candidates, random);
        for (int i = 0; i < Math.min(waterCount, Math.max(0, candidates.size() - 1)); i++)
            candidates.get(i).setTypeofTerrain(Terrain.SHALLOW_WATER);

         */
    }

    /// Métodos avanzados
    public Tile[] getNeighborTiles(int row, int col, int radius) {
        List<Tile> result = new ArrayList<>();
        for (int r = row - radius; r <= row + radius; r++)
            for (int c = col - radius; c <= col + radius; c++) {
                Tile tile = getTile(r, c);
                if (tile != null) result.add(tile);
            }
        return result.toArray(new Tile[0]);
    }

    /// Métodos básicos
    public double getHumidityLv() {
        double total = 0; int count = 0;
        for (Tile[] tiles: tiles) {for (Tile tile : tiles)
            if (!tile.getTypeofTerrain().isWater()) {
                total += tile.getHumidityLv();
                count++;
            }
        } return count == 0 ? 0 : total / count;
    }

    public Tile getTile(int row, int col) {
        return exists(row, col) ? tiles[row][col] : null;
    }

    public int getRows() { return tiles.length; }
    public int getCols() { return tiles[0].length; }

    public void print() {
        for (Tile[] row : tiles) {
            for (Tile tile : row) System.out.print(tile.contentView() + " ");
            System.out.println(" ");
        }
    }

    public boolean exists(int row, int col) {
        return row >= 0 && row < tiles.length && col >= 0 && col < tiles[0].length;
    }

    /** Acceso de paquete para servicios del mundo; no se expone a organismos. */
    public Tile[][] tiles() { return tiles; }
}
