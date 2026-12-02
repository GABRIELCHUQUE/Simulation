package Organismos;

import Algoritmos.Randomizer;
import Mundo.Configuracion.Parameters;
import Mundo.Fisico.Terrain;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Componentes.Biomass;
import Organismos.Componentes.Comportamientos.Behavior;
import Organismos.Componentes.Comportamientos.Behaviors;
import Organismos.Componentes.Estados.Animal.AnimalState;
import Organismos.Componentes.Estados.LifeformsStates;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Componentes.Organos.Cerebro.Brain;
import Organismos.Componentes.Organos.Stomach;
import Organismos.Componentes.Templates;
import Organismos.Componentes.UtilityAI.UtilityDecision;
import Taxonomy.Species;

import java.util.Set;

public class Animal extends Lifeform {
    /// Atributos
    private final Stomach stomach;
    private final Brain brain;

    private int awakeTime;

    private AnimalState state;

    /// Constructor
    public Animal() {
        super(Templates.FIRST_ANIMAL);
        this.stomach = new Stomach(genome.stomachCapacity(),
                genome.get(Gen.DIGESTION_RATE));
        this.brain = new Brain(getSpecies().getBehaviors());
        this.awakeTime = 0;
        this.state = LifeformsStates.ANIMAL_AWAKE;
    }

    public Animal(Species species) {
        super(species);
        this.stomach = new Stomach(genome.stomachCapacity(),
                genome.get(Gen.DIGESTION_RATE));
        this.brain = new Brain(species.getBehaviors());
        this.awakeTime = 0;
        this.state = LifeformsStates.ANIMAL_AWAKE;
    }

    public Animal(Species species, Genome genome, Behaviors behaviors) {
        super(species,genome);
        this.stomach = new Stomach(genome.stomachCapacity(),
                genome.get(Gen.DIGESTION_RATE));
        this.brain = new Brain(behaviors);
        this.awakeTime = 0;
        this.state = LifeformsStates.ANIMAL_AWAKE;
    }

    /// Ciclo de vida
    @Override
    public void turn() {
        state.turn(this);
    }

    private void execute(Behavior behavior, Tile[] area) {
        behavior.execute(area,this);
    }

    public boolean executeTurn() {
        if (isDead()) return true;

        addEnergy(stomach.process());
        metabolism(); reduceReproductionCooldown();
        advanceAwakeTime();

        if (isDead()) return true;
        if (isGrowing() && energy >= genome.get(Gen.MAX_ENERGY) * 0.35)
            grow();

        if (health < genome.get(Gen.MAX_HEALTH) && energy >= genome.get(Gen.MAX_ENERGY) * 0.75)
            curation();

        World world = World.getWorld();

        for (int i = 0; i < getMovementPoints(); i++) {
            Tile[] area = brain.myContext(world,
                    world.getTile(this),getVisionRadius());

            try {
                brain.updateLifeforms(area,this);
                Behavior behavior = brain.getBehavior(this);
                execute(behavior,area);
            } finally {
                brain.lostContext();
            }
        }

        return false;
    }

    public boolean executeRest() {
        if (isDead()) return true;

        addEnergy(stomach.process());
        metabolism(); reduceReproductionCooldown();
        if (reduceAwakeTime()) setState(LifeformsStates.ANIMAL_AWAKE);

        return false;
    }

    @Override
    protected void metabolism() {
        state.metabolism(this);
    }

    public void advanceAwakeTime() {
        awakeTime = Math.min(awakeTime + 1, Math.max(1, genome.get(Gen.MAX_AWAKE_TIME)));
    }

    public boolean reduceAwakeTime() {
        awakeTime = Math.max(awakeTime - 1, 0);
        double energyRoom = Math.max(0.0, genome.get(Gen.MAX_ENERGY) - energy);
        double recovered = Math.min(Parameters.REST_AMOUNT, Math.min(energyRoom
                ,reserve.energy()));

        if (recovered > 0) {
            reserve.decrease(recovered / reserve.density());
            energy += recovered;
        } return awakeTime == 0;
    }

    /// Métodos de alimentación
    public double consumeFromLifeform(Lifeform food) {
        if (food == null || food == this || getStomachRemainingCapacity() <= 0.01) return 0;

        double bite = Math.min(getStomachRemainingCapacity(),
                Math.max(1.0, genome.getNorm(Gen.JAW_STRENGTH) * 3.0));
        double accepted = 0;

        if (food instanceof Plant plant) {
            if (!canEatPlants() || plant.isDead()) return 0;
            Biomass harvested = plant.getBiomass().extract(Math.min(bite, plant.getBiomass().amount()));
            accepted += stomach.ingest(harvested);
        } else {
            if (!(food instanceof Animal) || !food.isDead()) return 0;
            Biomass reserveFood = food.getReserve().extract(Math.min(bite, food.getReserve().amount()));
            accepted += stomach.ingest(reserveFood);
            double remaining = Math.min(getStomachRemainingCapacity(), bite - accepted);
            if (remaining > 0) {
                Biomass bodyFood = food.getBiomass().extract(Math.min(remaining, food.getBiomass().amount()));
                accepted += stomach.ingest(bodyFood);
            }
        }
        return accepted;
    }

    /// Métodos reproductivos
    @Override
    protected void reproduction() {
        reproductionCooldown = genome.get(Gen.REPRODUCTION_COOLDOWN);
    }

    public void finishReproduction() {
        reproduction();
    }

    @Override
    public boolean canReproduce() {
        return super.canReproduce()
            && getEnergyProp() >= Parameters.REPRODUCTION_ENERGY_THRESHOLD
            && getHealthProp() >= Parameters.REPRODUCTION_HEALTH_THRESHOLD;
    }

    public boolean canMateWith(Animal other) {
        return other != null && other != this
                && canReproduce()
                && other.canReproduce()
                && getSpecies() == other.getSpecies();
    }

    public Behaviors replicateBehaviors() {
        return brain.replicateBehaviors();
    }

    /// Métodos de movimiento
    public boolean moveToward(Tile target) {
        if (target == null) return false;

        World world = World.getWorld();
        Tile from = world.getTile(this);

        if (from == null || from == target) return false;

        int distance = chebyshevDistance(from, target);

        Tile selected = null; int count = 0;

        for (Tile t : world.getNeighborTiles(from.getRow(), from.getCol(), 1)) {
            if (!isAvailableDestination(t, from)) continue;
            int auxDistance = chebyshevDistance(t,target);

            if (auxDistance > distance) continue;
            if (auxDistance < distance) {
                distance = auxDistance;
                count = 0;
            }

            if (Randomizer.nextInt(++count) == 0)
                selected = t;
        }

        brain.lostContext();
        return selected != null && world.move(this, from, selected);
    }

    public boolean moveAwayFrom(Tile[] area, Tile danger) {
        if (danger == null) return false;

        Tile from = getCurrentTile();
        if (from == null) return false;

        int distance = -1; int count = 0;
        Tile selected = null;

        for (Tile t: area) {
            if (!isAvailableDestination(t, from)) continue;
            int auxDistance = chebyshevDistance(t, danger);

            if (distance > auxDistance) continue;
            if (distance < auxDistance) {
                distance = auxDistance;
                count = 0;
            }

            if (Randomizer.nextInt(++count) == 0) {
                selected = t;
            }
        }

        brain.lostContext();
        return selected != null && World.getWorld().move(this, from, selected);
    }

    public boolean moveRandomly(Tile[] area) {
        Tile from = getCurrentTile();
        if (from == null || area == null) return false;

        Tile selected = null; int count = 0;

        for (Tile t: area) {
            if (!isAvailableDestination(t, from)) continue;
            if (Randomizer.nextInt(++count) == 0) selected = t;
        }

        brain.lostContext();
        return selected != null && World.getWorld()
                .move(this, from, selected);
    }

    private boolean isAvailableDestination(Tile tile, Tile current) {
        return tile != null && tile != current && tile.getSurface() == null
                && tile.getTypeofTerrain() == Terrain.EARTH;
    }

    private int chebyshevDistance(Tile first, Tile second) {
        return Math.max(Math.abs(first.getRow() - second.getRow()),
                Math.abs(first.getCol() - second.getCol()));
    }

    /// Consultas generales
    public Tile getCurrentTile() {
        return World.getWorld().getTile(this);
    }

    public double getAwakeTimeProp() {
        return Math.min(1.0, (double) awakeTime / Math.max(1, genome.get(Gen.MAX_AWAKE_TIME)));
    }

    public double getEnergyProp() {
        return Math.max(0.0, Math.min(1.0, energy / Math.max(1.0, genome.get(Gen.MAX_ENERGY))));
    }

    public double getStomachProp() {
        return stomach.getUsedCapacity();
    }

    public double getStomachRemainingCapacity() {
        return stomach.getRemainingCapacity();
    }

    private int getMovementPoints() {
        double movement = genome.getNorm(Gen.MOVEMENT_POINTS);;

        return (int) (movement * getHealthProp());
    }

    private int getVisionRadius() {
        return (int) genome.getNorm(Gen.VISION_RADIUS);
    }

    public double getHealthProp() {
        return Math.max(0.0, Math.min(1.0, health / Math.max(1.0, genome.get(Gen.MAX_HEALTH))));
    }

    public Set<Lifeform> getNearbyLifeforms() {
        return brain.getLifeforms();
    }

    public UtilityDecision getLastDecision() {
        return brain.getLastDecision();
    }

    public int getGen(Gen gen) {
        return genome.get(gen);
    }

    /// Consultas de dieta
    public double getDietValue() { return genome.getNorm(Gen.DIET); }

    public boolean canEatPlants() { return !isCarnivore(); }

    public boolean canHunt() { return getDietValue() > 2.5; }

    public boolean isHerbivore() { return getDietValue() <= 2.5; }

    public boolean isOmnivore() { return getDietValue() > 2.5 && getDietValue() <= 7.5;}

    public boolean isCarnivore() { return getDietValue() > 7.5; }

    private int getDietCategory() {
        if (isCarnivore()) return 2;
        if (isOmnivore()) return 1;
        return 0;
    }

    /// Consultas de fuerza
    public double getOffensiveForce() {
        double bodyRatio = biomass.amount() / Math.max(1.0, genome.get(Gen.MAX_BIOMASS));
        double condition = 0.35 + 0.65 * getEnergyProp();
        return Math.max(0.5, (2.0 + genome.getNorm(Gen.JAW_STRENGTH) * 3.0)
                * Math.max(0.25, Math.min(1.25, bodyRatio)) * condition);
    }

    public double getDefensiveForce() {
        double armor = genome.getNorm(Gen.ARMOR);
        return Math.max(0.1, getHealthProp() * getEnergyProp() * (1.0 + armor / 100.0));
    }

    /// Otros
    @Override
    public boolean caOccupy(Tile tile) {
        return tile != null && tile.getTypeofTerrain() != null
                && !tile.getTypeofTerrain().isWater() && tile.getSurface() == null;
    }

    @Override
    public void attachToWorld(Tile tile) {
        tile.setSurface(this);
    }

    public void setState(AnimalState state) {
        this.state = state;
    }

    @Override
    public String toString() {
        if (isDead()) return "X";
        if (isCarnivore()) return "C";
        if (isOmnivore()) return "O";
        return "H";
    }
}
