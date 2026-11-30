package Mundo.Fisico;

import Algoritmos.Randomizer;
import Mundo.Configuracion.Parameters;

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

        generateWaterPatches();
    }

    /** Genera pequeñas lagunas agrupadas usando el porcentaje configurado.
     * Se limita el agua para conservar suficiente terreno habitable.*/
    private void generateWaterPatches() {
        int total = tiles.length * tiles[0].length;
        int divisor = Math.max(1, Parameters.WATER_TILES_DIVISOR);
        int targetWaterTiles = Math.min(total / 10, total / divisor);
        int waterTiles = 0;
        int attempts = 0;

        while (waterTiles < targetWaterTiles && attempts++ < targetWaterTiles * 12 + 12) {
            int centerRow = Randomizer.nextInt(tiles.length);
            int centerCol = Randomizer.nextInt(tiles[0].length);
            int radius = Randomizer.randomRange(1, 2);

            for (int row = centerRow - radius; row <= centerRow + radius; row++) {
                for (int col = centerCol - radius; col <= centerCol + radius; col++) {
                    if (waterTiles >= targetWaterTiles) return;
                    if (row < 0 || row >= tiles.length || col < 0 || col >= tiles[0].length) continue;

                    int dr = row - centerRow;
                    int dc = col - centerCol;
                    if (dr * dr + dc * dc > radius * radius) continue;
                    if (Randomizer.probability(0.78)
                            && tiles[row][col].getTypeofTerrain() == Terrain.EARTH) {
                        tiles[row][col].setTypeofTerrain(Terrain.SHALLOW_WATER);
                        waterTiles++;
                    }
                }
            }
        }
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

    public Tile getTile(int row, int col) { return exists(row, col) ? tiles[row][col] : null; }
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
