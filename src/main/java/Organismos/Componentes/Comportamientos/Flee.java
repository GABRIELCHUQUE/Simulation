package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;

/** Aleja a la presa del depredador visible más cercano. */
public class Flee implements Behavior {
    @Override
    public void execute(Tile[] area, Animal animal) {
        if (area == null || animal == null) return;
        Tile current = animal.getCurrentTile();

        Tile threatOrigin = null;
        int distance = Integer.MAX_VALUE;

        for (Lifeform l: animal.getNearbyLifeforms()) {
            boolean ignore = (!(l instanceof Animal)
                    || l.isDead() || animal.getSpecies().equals(l.getSpecies()));
            if (ignore) continue;

            Tile tile = ((Animal) l).getCurrentTile();
            int auxDistance = Math.max(Math.abs(current.getRow() - tile.getRow()),
                    Math.abs(current.getCol() - tile.getCol()));
            if (auxDistance < distance) {
                distance = auxDistance;
                threatOrigin = tile;
            }
        }

        if (threatOrigin != null) animal.moveAwayFrom(area,threatOrigin);
        else animal.moveRandomly(area);
    }
}
