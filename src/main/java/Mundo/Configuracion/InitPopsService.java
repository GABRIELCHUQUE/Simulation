package Mundo.Configuracion;

import Mundo.Fisico.Terrain;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Componentes.Comportamientos.BehaviorFactory;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Componentes.Templates;
import Organismos.Plant;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Inicializa poblaciones usando las clases y el registro del mundo actual. */
public final class InitPopsService {
    public PopulationReport populateDefault(World world) {
        Objects.requireNonNull(world, "world no puede ser null");

        int rows = world.getMap().getRows();
        int cols = world.getMap().getCols();
        int capacity = rows * cols;
        int landCapacity = countLandTiles(world);

        int plants = Math.max(Parameters.MINIMUM_INITIAL_PLANTS,
                Math.min(landCapacity / Parameters.INITIAL_PLANT_LAND_DIVISOR,
                        (int) Math.round(capacity * Parameters.INITIAL_PLANT_DENSITY)));
        int herbivores = Math.max(Parameters.MINIMUM_INITIAL_HERBIVORES,
                Math.min(landCapacity / Parameters.INITIAL_HERBIVORE_LAND_DIVISOR,
                        (int) Math.round(capacity * Parameters.INITIAL_HERBIVORE_DENSITY)));
        // Una parte pequeña de los consumidores primarios son omnívoros para
        // que los tres caminos de alimentación existan desde el primer escenario.
        int omnivores = Math.max(0, (int) Math.round(herbivores * 0.20));
        int pureHerbivores = Math.max(0, herbivores - omnivores);
        int totalPrey = pureHerbivores + omnivores;
        int carnivores = capacity >= Parameters.CARNIVORE_START_CAPACITY
                ? Math.max(2, totalPrey / Parameters.HERBIVORE_PREY_PER_CARNIVORE)
                : 0;

        return populateInitial(world, plants, pureHerbivores, omnivores, carnivores);
    }

    /** Compatibilidad con llamadas que solo necesitan herbívoros y carnívoros. */
    public PopulationReport populateInitial(World world, int plants, int herbivores, int carnivores) {
        return populateInitial(world, plants, herbivores, 0, carnivores);
    }

    public PopulationReport populateInitial(World world, int plants, int herbivores,
                                            int omnivores, int carnivores) {
        Objects.requireNonNull(world, "world no puede ser null");
        if (plants < 0 || herbivores < 0 || omnivores < 0 || carnivores < 0) {
            throw new IllegalArgumentException("Las cantidades iniciales no pueden ser negativas");
        }

        int insertedPlants = insertPlants(world, plants);
        int insertedHerbivores = insertAnimals(world, herbivores, 1.0);
        int insertedOmnivores = insertAnimals(world, omnivores, 5.0);
        int insertedCarnivores = insertAnimals(world, carnivores, 9.0);
        return new PopulationReport(insertedPlants, insertedHerbivores,
                insertedOmnivores, insertedCarnivores);
    }

    private int countLandTiles(World world) {
        int land = 0;
        for (int row = 0; row < world.getMap().getRows(); row++) {
            for (int col = 0; col < world.getMap().getCols(); col++) {
                Tile tile = world.getMap().getTile(row, col);
                if (tile.getTypeofTerrain() == Terrain.EARTH) {
                    land++;
                }
            }
        }
        return land;
    }

    private int insertPlants(World world, int requested) {
        int inserted = 0;
        for (int i = 0; i < requested; i++) {
            if (!world.insertLifeform(new Plant())) {
                break;
            }
            inserted++;
        }
        return inserted;
    }

    private int insertAnimals(World world, int requested, double diet) {
        int inserted = 0;
        for (int i = 0; i < requested; i++) {
            Map<Gen, Integer> genes = new HashMap<>(Templates.animalTemplate());
            genes.put(Gen.DIET, (int) Math.round(diet * 100));
            if (diet > 7.5) {
                // Adaptaciones de caza: mandíbula más potente, mayor capacidad digestiva
                // y visión más amplia para encontrar alimento antes de agotar reservas.
                genes.put(Gen.JAW_STRENGTH, 40);
                genes.put(Gen.STOMACH_BIOMASS, 85);
                genes.put(Gen.DIGESTION_RATE, 40);
                genes.put(Gen.VISION_RADIUS, 120);
            }
            Genome genome = new Genome(genes);

            Animal animal = new Animal(genome,
                    BehaviorFactory.defaultBehaviors(genome.getNorm(Gen.DIET)));
            if (!world.insertLifeform(animal)) {
                break;
            }
            inserted++;
        }
        return inserted;
    }

    public record PopulationReport(int plants, int herbivores, int omnivores, int carnivores) {
        /** Constructor compatible con el informe anterior de tres categorías. */
        public PopulationReport(int plants, int herbivores, int carnivores) {
            this(plants, herbivores, 0, carnivores);
        }

        public int total() {
            return plants + herbivores + omnivores + carnivores;
        }
    }
}
