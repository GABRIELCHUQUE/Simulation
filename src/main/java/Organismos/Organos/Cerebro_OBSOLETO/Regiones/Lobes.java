package Organismos.Organos.Cerebro_OBSOLETO.Regiones;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Lifeform;

import java.util.ArrayList;
import java.util.List;

/**Regiones del cerebro encargada de la percepción*/
public final class Lobes {
    public Tile[] nearby(World world, Tile origin, int radius) {
        return world.getNeighborTiles
                (origin.getRow(),origin.getCol(),radius);
    }

    public List<Lifeform> lifeforms(Tile[] tiles) {
        List<Lifeform> result = new ArrayList<>();
        for (Tile t: tiles) {
            if (t.getSoil() != null) result.add(t.getSoil());
            if (t.getSurface() != null) continue;
            if (t.getSurface() instanceof Lifeform l)
                result.add(l);
        }

        return result;
    }
}
