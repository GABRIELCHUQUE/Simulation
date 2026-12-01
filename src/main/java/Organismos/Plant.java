package Organismos;

import Organismos.Componentes.Estados.LifeformsStates;
import Organismos.Componentes.Estados.Plantas.PlantState;
import Organismos.Vegetal.Reproduccion.LifeformsReproductions;
import Organismos.Vegetal.Reproduccion.ReproducePlStrategy;
import Estructuras.Plantas.RootSystem;

import Mundo.Fisico.Tile;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Templates;
import Organismos.Componentes.Biomass;
import Organismos.Componentes.Genetica.Genome;
import Taxonomía.Species;

public class Plant extends Lifeform {
    /// Atributos
    private final ReproducePlStrategy reproduction;
    private final RootSystem rootSystem;
    private PlantState state;

    /// Constructors
    public Plant() {
        super(new Genome(Templates.plantTemplate()));
        this.rootSystem = new RootSystem();
        this.state = LifeformsStates.PLANT_IN_DAY;
        this.reproduction = LifeformsReproductions.FRAGMENTATION;
    }

    public Plant(Genome genome, Species species, Biomass biomass, RootSystem rootSystem) {
        super(genome,species);
        this.energy = 0;
        this.biomass = biomass;
        this.reproduction = LifeformsReproductions.FRAGMENTATION;
        this.rootSystem = rootSystem;
        this.state = LifeformsStates.PLANT_IN_DAY;
    }

    /// Turno
    @Override
    public void turn() {
        state.turn(this);
    }

    public boolean executeTurn() {
        if (isDead()) return true;
        reduceReproductionCooldown();

        rootSystem.updateSystem();

        photosynthesis(); metabolism();

        if (isDead()) return true;
        if (health < genome.get(Gen.MAX_HEALTH) && energy >= genome.get(Gen.MAX_ENERGY) * 0.75) curation();
        if (isGrowing() && energy / Math.max(1.0, genome.get(Gen.MAX_ENERGY)) > 0.6) grow();

        if (hasEnergy(1.0)) {
            double budget = Math.min(2.0, (energy + reserve.energy()) / 10.0);
            int repairedRoots = rootSystem.growRoots(budget);
            if (repairedRoots > 0) {
                useEnergy(repairedRoots);
                budget = Math.max(0.0, budget - repairedRoots);
            }
            if (!isDead() && rootSystem.getIntegrity() > 80 && budget >= 1.0) {
                int newRoots = rootSystem.takeRoots(budget, genome.get(Gen.RESISTANCE_WATER));
                if (newRoots > 0) useEnergy(newRoots);
            }
        }

        if (isDead()) return true;
        if (canReproduce()) reproduction();
        return false;
    }

    /// Métodos vegetales
    public void photosynthesis() {
        state.photosynthesis(this);
    }

    public double photosynthesis(int light, double water) {
        int lightResistance = genome.get(Gen.LIGHT_RESISTANCE);
        if (light > lightResistance) health -= (light - lightResistance) /10.0;

        if (water <= 0 || light <= 0) return 0;

        double lightFactor = light/100.0;
        double waterFactor = water / genome.get(Gen.QUOTA_WATER);
        return genome.get(Gen.PHOTO_EFFICIENCY) * lightFactor *
                waterFactor * getAgeFactor();
    }

    public double collectWater() {
        return rootSystem.collectWater(genome.get(Gen.RESISTANCE_WATER),
                genome.get(Gen.QUOTA_WATER));
    }

    public void takeFirstRoot(Tile tile) {
        if (!rootSystem.isEmpty()) return;
        useEnergy(rootSystem.takeRoot
            (null, tile,10));
    }

    /// Métodos metabólicos
    public void metabolism() {
        state.metabolism(this);
    }

    @Override
    public double getQuota() {
        return super.getQuota() +
                0.15*(rootSystem.size() - 1);
    }

    /// Métodos reproductivos
    @Override
    protected void reproduction() {
        reproduction.reproduction(this);
        reproductionCooldown = genome.get(Gen.REPRODUCTION_COOLDOWN);
    }

    @Override
    public boolean canReproduce() {
        return super.canReproduce() &&
                (rootSystem.size() >= 4 && energy >= genome.get(Gen.MAX_ENERGY) * 0.75);
    }

    public RootSystem getRootSystem() {
        return rootSystem;
    }

    /// Otros
    @Override
    public boolean caOccupy(Tile tile) {
        if (tile == null) return false;
        if (tile.getTypeofTerrain().isWater()) return false;
        if (tile.getSoil() != null) return false;
        if (tile.getSubsoil() == null) return true;
        return rootSystem.contains(tile.getSubsoil());
    }

    @Override
    public void attachToWorld(Tile tile) {
        if (rootSystem.isEmpty()) takeFirstRoot(tile);
        tile.setSoil(this);
    }

    public void setState(PlantState state) {
        this.state = state;
    }

    @Override
    public boolean isDead() {
        boolean death = super.isDead();
        if (death) rootSystem.destroySystem();
        return death;
    }

    @Override
    public String toString() {
        return "P";
    }

    public String getStatus() {
        return String.format("%s |%s",
                super.getStatus(),rootSystem.infrastructure());
    }
}
