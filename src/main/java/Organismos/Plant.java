package Organismos;

import Organismos.Vegetal.Estados.DayState;
import Organismos.Vegetal.Estados.NightState;
import Organismos.Vegetal.Estados.PlantState;
import Organismos.Vegetal.Reproduccion.Fragmentation;
import Organismos.Vegetal.Reproduccion.ReproducePlStrategy;
import Estructuras.Plantas.RootSystem;

import Mundo.Fisico.Tile;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.GenesTemplates;
import Organismos.Componentes.Biomass;
import Organismos.Componentes.Genetica.Genome;

public class Plant extends Lifeform {
    /// Estatico
    public static final PlantState DAY_STATE = new DayState();
    public static final PlantState NIGHT_STATE = new NightState();

    /// Atributos
    private final ReproducePlStrategy reproduction;
    private final RootSystem rootSystem;
    private PlantState state;

    /// Constructors
    public Plant() {
        super(new Genome(GenesTemplates.plantTemplate()));
        this.rootSystem = new RootSystem();
        this.state = new DayState();
        this.reproduction = new Fragmentation();
    }

    public Plant(Genome genome, Biomass biomass, RootSystem rootSystem) {
        super(genome);
        this.energy = 0;
        this.biomass = biomass;
        this.reproduction = new Fragmentation();
        this.rootSystem = rootSystem;
        this.state = new DayState();
    }

    /// Turno
    @Override
    public void turn() {
        rootSystem.updateSystem();

        photosynthesis(); metabolism();

        if (health < genome.get(Gen.MAX_HEALTH)) curation();
        if ((isGrowing()) && (energy / genome.get(Gen.MAX_ENERGY) > 0.9)) grow();

        if (hasEnergy(genome.get(Gen.MAX_ENERGY))) {
            double budget = (energy + reserve.energy())/10.0;
            budget -= useReserve(rootSystem.growRoots(budget));

            if (rootSystem.getIntegrity() > 80)
                useReserve(rootSystem.takeRoots(budget,
                        genome.get(Gen.RESISTANCE_WATER)));
        }

        if (hasEnergy(genome.get(Gen.MAX_ENERGY) * 2))
            reproduction();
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
    @Override
    protected void metabolism() {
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
