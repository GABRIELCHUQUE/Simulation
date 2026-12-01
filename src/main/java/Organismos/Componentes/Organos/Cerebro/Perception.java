package Organismos.Componentes.Organos.Cerebro;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Lifeform;

import java.util.HashSet;
import java.util.Set;

/** Obtiene los elementos que se encuentran dentro del campo visual. */
public final class Perception {
    public Tile[] nearby(World world, Tile origin, int radius) {
        return world.getNeighborTiles
                (origin.getRow(),origin.getCol(),radius);
    }

    public Set<Lifeform> lifeforms(Tile[] tiles) {
        Set<Lifeform> result = new HashSet<>();

        for (Tile t: tiles) {
            if (t.getSoil() != null) result.add(t.getSoil());
            if (t.getSurface() == null) continue;
            if (t.getSurface() instanceof Lifeform l)
                result.add(l);
        }

        return result;
    }
}
