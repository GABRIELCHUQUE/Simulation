package Mundo.Fisico;

import Mundo.Ambiente.CycleDayNight;
import Mundo.Ambiente.Environment;
import Mundo.Poblacion.CorpsesManager;
import Mundo.Poblacion.PopulationManager;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;

import java.util.*;

/** Orquesta el reloj, ambiente y ciclo de vida de la población. */
public class World {
    /// Estatico
    static private World world = null;

    /// Componentes
    private final WorldMap map;

    private final CycleDayNight cycle = new CycleDayNight();
    private final Environment environment = new Environment();

    private final PopulationManager popManager = new PopulationManager();
    private final CorpsesManager corpsesManager = new CorpsesManager();

    private final Set<Lifeform> countedDeaths = new HashSet<>();
    private long birthCount;
    private long animalBirthCount;
    private long plantBirthCount;
    private long deathCount;
    private long animalDeathCount;
    private long plantDeathCount;
    private long killCount;
    private long movementCount;
    private final Deque<String> recentEvents = new ArrayDeque<>();
    private static final int MAX_RECENT_EVENTS = 40;

    /// Constructor
    private World(int rows, int cols) {
        this.map = new WorldMap(rows,cols);
    }

    /// Turno
    public void turn() {
        cycle.updateLightLevel(); environmentalEffects();

        for (Lifeform lifeform : popManager.snapshot()) {
            lifeform.turn();
            if (cycle.isEndOfDay()) lifeform.growOld();
        }

        cycle.advanceHour();
    }

    /// Métodos de documentación
    private void addEvent(String event) {
        recentEvents.addFirst(event);
        while (recentEvents.size() > MAX_RECENT_EVENTS) recentEvents.removeLast();
    }

    /// Métodos de población
    public void insertLifeform(Lifeform lifeform) {
        popManager.insertRandom(lifeform);
    }

    public boolean insertLifeform(Lifeform lifeform, int row, int col) {
        return popManager.insertAt(lifeform,row,col);
    }

    public void recordBirth(Lifeform offspring) {
        if (offspring != null) {
            birthCount++;
            if (offspring instanceof Animal) animalBirthCount++;
            else if (offspring instanceof Plant) plantBirthCount++;
            addEvent("Nacimiento: " + offspring.getClass().getSimpleName() + " #" + offspring.getId());
        }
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

    public PopulationManager getPopManager() {
        return popManager;
    }

    public CorpsesManager getCorpsesManager() {
        return corpsesManager;
    }

    /// Otros
    public boolean hasLight() {
        return cycle.hasLight();
    }

    public boolean move(Lifeform lifeform, Tile from, Tile to) {
        boolean moved = popManager.move(lifeform, from, to);
        if (moved) movementCount++;
        return moved;
    }

    /// Singleton
    public static synchronized World getWorld() {
        return getWorld(100,80);
    }

    public synchronized static World getWorld(int rows, int cols) {
        if (world == null) world = new World(rows,cols);
        return world;
    }
}
