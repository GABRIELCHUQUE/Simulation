package Mundo.Configuracion;

public final class InitPopsService {
/*
    public PopulationReport populateInitial(WorldContext world, int plants, int herbivores, int carnivores) {
        if (world == null) throw new IllegalArgumentException("Se requiere un mundo");
        if (plants < 0 || herbivores < 0 || carnivores < 0)
            throw new IllegalArgumentException("Las cantidades iniciales no pueden ser negativas");
        int planted = insert(world, Plant::new, plants);
        int herb = insert(world, Herbivore::new, herbivores);
        int carn = insert(world, Carnivore::new, carnivores);
        return new PopulationReport(planted, herb, carn);
    }

    public PopulationReport populateDefault(WorldContext world) {
        if (world == null) throw new IllegalArgumentException("Se requiere un mundo");
        int capacity = world.getRows() * world.getCols();
        int landCapacity = 0;
        for (int row = 0; row < world.getRows(); row++)
            for (int col = 0; col < world.getCols(); col++)
                if (world.getTile(row, col).getTypeofTerrain() == Terrain.EARTH) landCapacity++;

        int plants = Math.max(SimulationParameters.World.MINIMUM_INITIAL_PLANTS,
                Math.min(landCapacity / SimulationParameters.World.INITIAL_PLANT_LAND_DIVISOR,
                        (int) Math.round(capacity * SimulationParameters.World.INITIAL_PLANT_DENSITY)));
        int herbivores = Math.max(SimulationParameters.World.MINIMUM_INITIAL_HERBIVORES,
                Math.min(landCapacity / SimulationParameters.World.INITIAL_HERBIVORE_LAND_DIVISOR,
                        (int) Math.round(capacity * SimulationParameters.World.INITIAL_HERBIVORE_DENSITY)));
        int carnivores = capacity >= SimulationParameters.World.CARNIVORE_START_CAPACITY
                ? Math.max(1, (int) Math.round(capacity * SimulationParameters.World.INITIAL_CARNIVORE_DENSITY))
                : 0;
        return populateInitial(world, plants, herbivores, carnivores);
    }

    private int insert(WorldContext world, java.util.function.Supplier<? extends OrganismosV3.Lifeform> factory,
                       int requested) {


        int inserted = 0;
        for (int i = 0; i < requested; i++) {
            if (!world.insertLifeformRandomly(factory.get())) break;
            inserted++;
        }
        return inserted;
    }

 */
}
