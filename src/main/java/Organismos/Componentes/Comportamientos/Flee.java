package Organismos.Componentes.Comportamientos;

import Algoritmos.Randomizer;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;

import java.util.ArrayList;
import java.util.List;

public class Flee {

    public boolean moveAwayFrom(Tile danger) {
        if (danger == null) return false;
        Tile from = getCurrentTile();
        if (from == null) return false;

        int currentDistance = chebyshevDistance(from, danger);
        int bestDistance = -1;
        List<Tile> candidates = new ArrayList<>();
        for (Tile candidate : World.getWorld().getNeighborTiles(from.getRow(), from.getCol(), 1)) {
            if (!isAvailableDestination(candidate, from)) continue;
            int distance = chebyshevDistance(candidate, danger);
            if (distance > bestDistance) {
                bestDistance = distance;
                candidates.clear();
                candidates.add(candidate);
            } else if (distance == bestDistance) {
                candidates.add(candidate);
            }
        }
        if (candidates.isEmpty()) return false;
        // Si no existe una salida que aumente la distancia, se elige el vecino menos peligroso.
        Tile next = Randomizer.choose(candidates);
        return next != null && World.getWorld().move(this, from, next);
    }

}
