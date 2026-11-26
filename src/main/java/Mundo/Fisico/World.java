package Mundo.Fisico;

import Mundo.Ambiente.CycleDayNight;
import Mundo.Ambiente.Environment;
import Mundo.Poblacion.CorpsesManager;
import Mundo.Poblacion.PopulationManager;
import Organismos.Lifeform;

import java.util.*;

public class World {
    /// Estatico
    static private World world = null;

    /// Componentes
    private final WorldMap map;

    private final CycleDayNight cycle = new CycleDayNight();
    private final Environment environment = new Environment();

    private final PopulationManager popManager = new PopulationManager();
    private final CorpsesManager corpsesManager = new CorpsesManager();

    /// Constructor
    private World(int rows, int cols) {
        this.map = new WorldMap(rows,cols);
    }

    /// Turno
    public void turn() {
        cycle.updateLightLevel(); environmentalEffects();

        for (Lifeform lifeform : popManager.snapshot()) {
            if (lifeform.isDead()) {
                corpsesManager.decompose(lifeform);
                if (corpsesManager.decomposed(lifeform))
                    popManager.unregister(lifeform);
                continue;
            }

            lifeform.turn();
            if (cycle.isEndOfDay()) lifeform.growOld();
        }

        cycle.advanceHour();
    }

    /// Métodos de población
    public void insertLifeform(Lifeform lifeform) {
        popManager.insertRandom(lifeform);
    }

    public void insertLifeform(Lifeform lifeform, int row, int col) {
        popManager.insertAt(lifeform,row,col);
    }

    /// Métodos ambientales
    private void environmentalEffects() {
        environment.update(map,cycle.getLightLv());
    }

    /// Getters
    public Tile[] getNeighborTiles(int row, int col, int radius) {
        return map.getNeighborTiles(row,col,radius);
    }

    public Tile getTile(Lifeform lifeform) {
        return popManager.locationOf(lifeform);
    }

    public int getLightLv() {
        return cycle.getLightLv();
    }

    public int getPopSize() {
        return popManager.popSize();
    }

    public Set<Lifeform> getLifeforms() {
        return popManager.snapshot();
    }

    public double getHumidityLv() {
        return map.getHumidityLv();
    }

    public WorldMap getMap() {
        return map;
    }

    /// Otros
    public boolean hasLight() {
        return cycle.hasLight();
    }

    public void move(Lifeform lifeform, Tile from, Tile to) {
        popManager.move(lifeform,from,to);
    }

    /// Singleton
    public static World getWorld() {
        return getWorld(100,80);
    }

    public static World getWorld(int rows, int cols) {
        if (world == null) world = new World(rows,cols);
        return world;
    }
}
