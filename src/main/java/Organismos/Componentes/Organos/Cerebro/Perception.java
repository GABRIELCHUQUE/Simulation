package Organismos.Componentes.Organos.Cerebro;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;

import java.util.HashSet;
import java.util.Set;

/** Obtiene los elementos que se encuentran dentro del campo visual. */
public final class Perception {
    public Tile[] nearby(World world, Tile origin, int radius) {
        return world.getNeighborTiles
                (origin.getRow(),origin.getCol(),radius);
    }

    public void lifeforms(Tile[] tiles, Set<Lifeform> toUpdate, Animal me) {
        if (tiles == null) return;

        toUpdate.clear();

        for (Tile tile : tiles) {
            if (tile == null) continue;
            Plant plant = tile.getSoil();
            if (plant != null) toUpdate.add(plant);
            if (tile.getSurface() instanceof Animal animal
                    && animal != me) {
                toUpdate.add(animal);
            }
        }
    }
}
