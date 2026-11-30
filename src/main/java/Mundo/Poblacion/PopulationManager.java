package Mundo.Poblacion;

import Algoritmos.Randomizer;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Mundo.Fisico.WorldMap;
import Organismos.Lifeform;
import Organismos.Plant;

import java.util.*;

/** Gestiona inserción, ocupación, movimiento e índices de los organismos. */
public final class PopulationManager {
    /// Atributos
    private final PopulationRegister register = new PopulationRegister();

    /// Métodos de inserción
    public boolean insertRandom(Lifeform lifeform) {
        if (lifeform == null) return false;

        WorldMap map = World.getWorld().getMap();
        int total = map.getRows() * map.getCols();
        int start = Randomizer.nextInt(total);

        for (int offset = 0; offset < total; offset++) {
            int index = (start + offset) % total;
            Tile tile = map.getTile(index / map.getCols(), index % map.getCols());
            if (lifeform.caOccupy(tile) && insertAt(lifeform,tile)) return true;
        } return false;
    }

    public boolean insertAt(Lifeform lifeform, int row, int col) {
        World world = World.getWorld();
        Tile tile = world.getMap().getTile(row,col);
        return insertAt(lifeform,tile);
    }

    private boolean insertAt(Lifeform lifeform, Tile tile) {
        if (lifeform == null || tile == null || register.contains(lifeform)) return false;
        if (!lifeform.caOccupy(tile)) return false;
        lifeform.attachToWorld(tile); register.register(lifeform, tile); return true;
    }

    /// Métodos de locación
    public Tile locationOf(Lifeform lifeform) {
        return register.locationOf(lifeform);
    }

    public boolean move(Lifeform lifeform, Tile from, Tile to) {
        if (lifeform == null || lifeform instanceof Plant || from == null || to == null || from == to)
            return false;

        WorldMap map = World.getWorld().getMap();

        if (!map.exists(from.getRow(), from.getCol()) || !map.exists(to.getRow(), to.getCol())) return false;
        if (from.getSurface() != lifeform || register.locationOf(lifeform) != from) return false;
        if (to.getSurface() != null || to.getTypeofTerrain().isWater()) return false;
        from.setSurface(null); to.setSurface(lifeform);
        register.move(lifeform,to);
        return true;
    }

    /// Métodos de gestión
    public Lifeform lifeformById(int id) {
        return register.lifeformById(id);
    }

    public Tile unregister(Lifeform lifeform) {
        Tile tile = register.unregister(lifeform);
        if (tile == null) return null;

        if (lifeform instanceof Plant && tile.getSoil() == lifeform)
            tile.setSoil(null);
        else if (!(lifeform instanceof Plant) && tile.getSurface() == lifeform)
            tile.setSurface(null);

        return tile;
    }

    /// Métodos básicos
    public boolean contains(Lifeform lifeform) {
        return register.contains(lifeform);
    }

    public int popSize() {
        return register.size();
    }

    public Set<Lifeform> snapshot() {return register.snapshot();}
}
