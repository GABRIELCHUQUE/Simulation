package Mundo.Ambiente;

import Algoritmos.Randomizer;
import Mundo.Configuracion.Parameters;
import Mundo.Fisico.Tile;
import Mundo.Fisico.WorldMap;

public final class Environment {
    public void update(WorldMap map, int lightLevel) {
        if (map == null) throw new IllegalArgumentException("Mapa requerido");

        evaporate(map,lightLevel);
        if (Randomizer.probability(Parameters.PRECIPITATION_CHANCE))
            rain(map);
    }

    private void rain(WorldMap map) {
        for (Tile[] rows: map.tiles()) for (Tile tile: rows)
            tile.setHumidityLv(tile.getHumidityLv() + Parameters.RAIN_HUMIDITY_GAIN);
    }

    private void evaporate(WorldMap map, int lightLevel) {
        double loss = lightLevel / Parameters.EVAPORATION_DIVISOR;
        for (Tile[] row : map.tiles()) for (Tile tile : row)
            tile.setHumidityLv(tile.getHumidityLv() - loss);
    }
}
