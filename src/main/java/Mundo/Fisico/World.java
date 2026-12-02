package Mundo.Fisico;

import Mundo.Ambiente.CycleDayNight;
import Mundo.Ambiente.Environment;
import Mundo.Poblacion.CorpsesManager;
import Mundo.Poblacion.PopulationManager;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;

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

    private long birthCount;
    private long animalBirthCount;
    private long plantBirthCount;
    private long animalDeathCount;
    private long plantDeathCount;
    private long killCount;
    private long movementCount;
    private final Deque<String> recentEvents = new ArrayDeque<>();
    private static final int MAX_RECENT_EVENTS = 40;

    private final int landTiles;
    private final int waterTiles;

    /// Constructor
    private World(int rows, int cols) {
        this.map = new WorldMap(rows,cols);
        this.landTiles = calculateLandTileCount();
        this.waterTiles = calculateWaterTileCount();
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
    public boolean insertLifeform(Lifeform lifeform) {
        return popManager.insertRandom(lifeform);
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

    public void recordKill(Animal attacker, Animal defender) {
        if (attacker != null && defender != null) {
            killCount++;
            addEvent("Asesinato: animal #" + attacker.getId() + " abatió a #" + defender.getId());
        }
    }

    /// Métodos ambientales
    private void environmentalEffects() {
        environment.update(map,cycle.getLightLv());
    }

    /// Consultas
    public List<String> getRecentEvents() {
        return Collections.unmodifiableList(new ArrayList<>(recentEvents));
    }

    public long getBirthCount() {
        return birthCount;
    }

    public long getAnimalBirthCount() {
        return animalBirthCount;
    }

    public long getPlantBirthCount() {
        return plantBirthCount;
    }

    public long getDeathCount() {
        return animalDeathCount + plantDeathCount;
    }

    public long getAnimalDeathCount() {
        return animalDeathCount;
    }

    public long getPlantDeathCount() {
        return plantDeathCount;
    }

    public long getKillCount() {
        return killCount;
    }

    public long getMovementCount() {
        return movementCount;
    }

    public int getLivingPopulation() {
        int count = 0;
        for (Lifeform lifeform : popManager.snapshot()) if (!lifeform.isDead()) count++;
        return count;
    }

    public int getPlantCount() {
        int count = 0;
        for (Lifeform lifeform : popManager.snapshot()) if (lifeform instanceof Plant && !lifeform.isDead()) count++;
        return count;
    }

    public int getHerbivoreCount() {
        int count = 0;
        for (Lifeform lifeform : popManager.snapshot()) {
            if (lifeform instanceof Animal animal && !animal.isDead() && animal.isHerbivore()) count++;
        }
        return count;
    }

    public int getOmnivoreCount() {
        int count = 0;
        for (Lifeform lifeform : popManager.snapshot()) {
            if (lifeform instanceof Animal animal && !animal.isDead() && animal.isOmnivore()) count++;
        }
        return count;
    }

    public int getCarnivoreCount() {
        int count = 0;
        for (Lifeform lifeform : popManager.snapshot()) {
            if (lifeform instanceof Animal animal && !animal.isDead() && animal.isCarnivore()) count++;
        }
        return count;
    }

    public int getCorpseCount() {
        int count = 0;
        for (Lifeform lifeform : popManager.snapshot()) if (lifeform.isDead()) count++;
        return count;
    }

    public int getLandTiles() {
        return landTiles;
    }

    public int getWaterTiles() {
        return waterTiles;
    }

    private int calculateWaterTileCount() {
        int count = 0;
        for (int row = 0; row < map.getRows(); row++) {
            for (int col = 0; col < map.getCols(); col++) {
                Tile tile = map.getTile(row, col);
                if (tile.getTypeofTerrain() != null && tile.getTypeofTerrain().isWater()) count++;
            }
        }
        return count;
    }

    private int calculateLandTileCount() {
        int count = 0;
        for (int row = 0; row < map.getRows(); row++) {
            for (int col = 0; col < map.getCols(); col++) {
                Tile tile = map.getTile(row, col);
                if (tile.getTypeofTerrain() != null && !tile.getTypeofTerrain().isWater()) count++;
            }
        } return count;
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

    public boolean canAddAnimal(Animal animal) {
        if (animal == null) return false;
        int land = Math.max(1, getLandTiles());
        if (animal.isCarnivore()) {
            int prey = getHerbivoreCount() + getOmnivoreCount();
            if (prey < Mundo.Configuracion.Parameters.MIN_HERBIVORE_PREY_FOR_CARNIVORES) {
                return false;
            }
            int cap = Math.max(1, prey / Mundo.Configuracion.Parameters.HERBIVORE_PREY_PER_CARNIVORE);
            return getCarnivoreCount() < cap;
        }
        int cap = Math.max(4, (int) Math.ceil(land * 0.08));
        return getHerbivoreCount() + getOmnivoreCount() < cap;
    }

    public void recordAnimalDead(Animal animal) {
        animalDeathCount++;
        addEvent("Muerte: Animal #" + animal.getId());
    }

    public void recordPlantDead(Plant plant) {
        plantDeathCount++;
        addEvent("Muerte: Planta #" + plant.getId());
    }

    /// Singleton
    public static synchronized World getWorld() {
        return getWorld(100,80);
    }

    public synchronized static World getWorld(int rows, int cols) {
        if (world == null) world = new World(rows,cols);
        return world;
    }

    public static synchronized World resetWorld(int rows, int cols) {
        world = new World(rows, cols);
        return world;
    }
}
