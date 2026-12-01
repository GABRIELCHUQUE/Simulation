package Organismos;

import Organismos.Componentes.Genetica.Gen;
import Mundo.Fisico.Tile;
import Organismos.Componentes.Biomass;
import Organismos.Componentes.Genetica.Genome;
import Taxonomía.Species;

import java.util.Objects;

/** Base común para los seres vivos: salud, energía, biomasa, crecimiento y edad. */
public abstract class Lifeform {
    /// Atributos
    private int id;

    protected final Genome genome;

    protected double health;
    protected double energy;

    protected Biomass reserve;
    protected Biomass biomass;

    protected int reproductionCooldown;
    private int growthProgress;
    private int age;

    private final Species species;

    /// Constructor
    public Lifeform(Genome genome, Species species) {
        this.genome = Objects.requireNonNull(genome, "El genoma no puede ser null");
        this.health = genome.get(Gen.MAX_HEALTH);
        this.energy = genome.get(Gen.MAX_ENERGY);
        this.reserve = new Biomass(0,genome
                .getNorm(Gen.BIOMASS_DENSITY));
        this.biomass = new Biomass(genome.get(Gen.MAX_BIOMASS),
                genome.getNorm(Gen.BIOMASS_DENSITY));
        this.reproductionCooldown = 0;
        this.growthProgress = 0;
        this.age = 0;

        this.species = species;
    }

    public Lifeform(Genome genome) {
        this(genome,new Species(genome.getGenes(),null,null));
    }

    /// Ciclo de vida
    public abstract void turn();

    /** Se invoca una vez al día, no una vez por turno/hora.*/
    public void growOld() {
        age++;
    }

    protected double getAgeFactor() {
        int oldAge = genome.get(Gen.OLD_AGE_START);
        if (age < oldAge) return 1.0;
        return Math.exp(-0.02 * age - oldAge);
    }

    protected abstract void metabolism();

    public boolean isDead() {
        return health <= 0.0;
    }

    public boolean hasEdibleBiomass() {
        return reserve.amount() + biomass.amount() > 0.05;
    }

    public boolean isGrowing() {
        return growthProgress < genome.get(Gen.MATURITY);
    }

    /// Métodos energéticos
    protected boolean hasEnergy(double amount) {
        return hasEnergy(amount,true);
    }

    protected boolean hasEnergy(double amount, boolean preserveBiomass) {
        if (amount <= 0) return true;
        double available = energy + reserve.energy();
        if (!preserveBiomass) {
            available += availableBiomass() * biomass.density();
        }
        return available + 1.0e-9 >= amount;
    }

    private double availableBiomass() {
        return Math.max(0.0, biomass.amount() - minimumBodyBiomass());
    }

    private double minimumBodyBiomass() {
        return genome.get(Gen.MAX_BIOMASS) * genome.getNorm(Gen.MIN_BIOMASS);
    }

    public double getQuota() {
        double quota = genome.getNorm(Gen.QUOTA_ENERGY);
        return Math.max(0.1, quota * biomass.amount() + (quota / 1.81) * reserve.amount());
    }

    /// Métodos de consumo
    /** Consume energía primero, después reservas y por último, biomasa corporal. */
    public double useEnergy(double amount) {
        return useEnergy(amount,true);
    }

    /** Consume primero las reservas; se usa para crecimiento y costos reproductivos. */
    public double useReserve(double amount) {
        return useReserve(amount,true);
    }

    private double useEnergy(double amount, boolean callback) {
        double used = amount;

        double consumed = Math.min(energy,amount);
        energy -= consumed; amount -= consumed;
        if (amount <= 1.0e-9) return used;

        if (callback) amount -= useReserve(amount,false);

        if (amount > 0)
            return used - consumeBiomass(amount);
        return used;
    }

    private double useReserve(double amount, boolean callback) {
        double used = amount;

        double consumed = extractReserve(amount);
        amount -= consumed;
        if (amount <= 1.0e-9) return used;

        if (callback) amount -= useEnergy(amount,false);

        if (amount > 0)
            return used - consumeBiomass(amount);
        return used;
    }

    private double consumeBiomass(double remaining) {
        double bodyEnergyAvailable = availableBiomass() * biomass.density();
        double bodyEnergyUsed = Math.min(bodyEnergyAvailable,remaining);

        if (bodyEnergyUsed > 0) {
            biomass.decrease(bodyEnergyUsed / biomass.density());
            remaining -= bodyEnergyUsed;
        }

        if (remaining > 1.0e-9) receiveTrueDamage(remaining);
        return remaining;
    }

    /// Métodos de almacenamiento y extracción
    private double extractReserve(double amount) {
        double biomassDensity = reserve.density();

        double biomassRequired = amount / biomassDensity;
        double biomassExtracted = Math.min(reserve.amount(),biomassRequired);
        reserve.decrease(biomassExtracted);

        return biomassExtracted * biomassDensity;
    }

    /** Añade energía; el excedente se almacena como biomasa y luego como reserva. */
    public void addEnergy(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) return;

        double energyRoom = Math.max(0.0, genome.get(Gen.MAX_ENERGY) - energy);
        double added = Math.min(energyRoom, amount);
        energy += added; amount -= added;
        if (amount <= 1.0e-9) return;

        double density = biomass.density();
        double biomassRoom = Math.max(0.0, genome.get(Gen.MAX_BIOMASS) - biomass.amount());
        double biomassAdded = Math.min(biomassRoom, amount / density);
        biomass.increase(biomassAdded);
        amount -= biomassAdded * density;
        if (amount > 1.0e-9) reserve.increase(amount / reserve.density());
    }

    /// Métodos de salud y crecimiento
    /** Daño físico mitigado por ARMOR (expresado como porcentaje de reducción). */
    public double receiveDamage(double amount) {
        if (amount <= 0 || !Double.isFinite(amount) || isDead()) return 0;
        double armorPercent = genome.getNorm(Gen.ARMOR) / 100.0;
        double applied = amount * (1.0 - armorPercent);
        health = Math.max(0.0, health - applied);
        return applied;
    }

    protected double receiveTrueDamage(double amount) {
        if (amount <= 0 || !Double.isFinite(amount) || isDead()) return 0;
        double applied = Math.min(health,amount);
        health = Math.max(0.0,health - applied);
        return applied;
    }

    protected void curation() {
        double percent = getEnergyProp();
        if (percent <= 0.7 || health >= genome.get(Gen.CURATION_FACTOR)) return;

        double factor = Math.min(genome.get(Gen.CURATION_FACTOR),
                genome.get(Gen.MAX_HEALTH) - health);
        if (!hasEnergy(factor)) return;

        health = Math.min(genome.get(Gen.MAX_HEALTH), health + useEnergy(factor));
    }

    protected void grow() {
        if (!isGrowing()) return;
        int growFactor = (int) genome.getNorm(Gen.GROW_FACTOR);
        int needed = Math.min(genome.get(Gen.MATURITY) - growthProgress, growFactor);
        if (!hasEnergy(needed)) return;
        int gained = (int) Math.floor(useEnergy(needed) + 1.0e-9);
        growthProgress = Math.min(genome.get(Gen.MATURITY), growthProgress + gained);
    }

    /// Métodos reproductivos
    protected abstract void reproduction();

    public Genome replicateGenes() {
        return genome.replicate();
    }

    public boolean canReproduce() {
        return !isGrowing() && reproductionCooldown == 0;
    }

    protected void reduceReproductionCooldown() {
        reproductionCooldown = Math.max(0, reproductionCooldown - 1);
    }

    /// Otros
    public Species getSpecies() { return species; }

    public double getEnergyProp() {
        return energy / genome.get(Gen.MAX_ENERGY);
    }

    public Biomass getReserve() { return reserve; }

    public Biomass getBiomass() { return biomass; }

    public int getId() { return id; }

    public int getAge() { return age; }

    public int getGrowthProgress() { return growthProgress; }

    public double getHealth() { return health; }

    public double getEnergy() { return energy; }

    public Genome getGenome() { return genome; }

    public int getGen(Gen gen) { return genome.get(gen); }

    public void setId(int id) {
        this.id = id;
    }

    public abstract boolean caOccupy(Tile tile);

    public abstract void attachToWorld(Tile tile);

    public String getStatus() {
        return String.format(
                "Salud: %.1f/%d | Energía: %.1f/%d | Biomasa: %.1f | Reserva: %.1f | Crecimiento: %d/%d | Edad: %d días",
                health, genome.get(Gen.MAX_HEALTH), energy, genome.get(Gen.MAX_ENERGY),
                biomass.amount(), reserve.amount(), growthProgress, genome.get(Gen.MATURITY), age);
    }

    /** Estado inicial reducido para descendientes, sin crear organismos adultos artificiales. */
    public void initializeNewborn(double energyRatio, double biomassRatio) {
        health = genome.get(Gen.MAX_HEALTH);
        energy = genome.get(Gen.MAX_ENERGY) * Math.max(0.0, Math.min(1.0, energyRatio));
        biomass = new Biomass(genome.get(Gen.MAX_BIOMASS)
                * Math.max(0.05, Math.min(1.0, biomassRatio)), biomass.density());
        reserve = new Biomass(0, biomass.density());
        growthProgress = 0;
        age = 0;
    }
}
