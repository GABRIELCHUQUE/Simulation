package Organismos;

import Organismos.Componentes.Genetica.Gen;
import Mundo.Fisico.Tile;
import Organismos.Componentes.Biomass;
import Organismos.Componentes.Genetica.Genome;

public abstract class Lifeform {
    /// Atributos
    private int id;

    protected Genome genome;

    protected double health;
    protected double energy;

    protected Biomass reserve;
    protected Biomass biomass;

    private int growthProgress;
    private int age;

    /// Constructor
    public Lifeform(Genome genome) {
        this.genome = genome;
        this.health = genome.get(Gen.MAX_HEALTH);
        this.energy = genome.get(Gen.MAX_ENERGY);
        this.biomass = new Biomass(genome.get(Gen.MAX_BIOMASS),
                genome.getNorm(Gen.BIOMASS_DENSITY));
        this.reserve = new Biomass(0,genome
                .getNorm(Gen.BIOMASS_DENSITY));
        this.growthProgress = 0;
        this.age = 0;
    }

    /// Ciclo de vida
    public abstract void turn();

    public void growOld() {
        age++;
    }

    protected double getAgeFactor() {
        int oldAge = genome.get(Gen.OLD_AGE_START);
        if (age < oldAge) return 1.0;
        double yearsOld = age - oldAge;
        return Math.exp(-0.02 * yearsOld);
    }

    protected abstract void metabolism();

    public boolean isDead() {
        return health <= 0;
    }

    public boolean isGrowing() {
        return growthProgress < genome.get(Gen.MATURITY);
    }

    /// Métodos energéticos
    protected boolean hasEnergy(double amount) {
        return hasEnergy(amount,true);
    }

    protected boolean hasEnergy(double amount, boolean preserveBiomass) {
        double total = energy + reserve.energy();
        if (preserveBiomass) return total >= amount;

        total += availableBiomass() * genome.getNorm(Gen.BIOMASS_DENSITY);

        return total >= amount;
    }

    private double availableBiomass() {
        return Math.max(0,biomass.amount() -
                genome.get(Gen.MAX_BIOMASS) *
                        genome.getNorm(Gen.MIN_BIOMASS));
    }

    public double getQuota() {
        double quota = genome.getNorm(Gen.QUOTA_ENERGY);
        return quota * biomass.amount() + (quota / 1.81) * reserve.amount() ;
    }

    /// Métodos de consumo
    public double useEnergy(double amount) {
        return useEnergy(amount,true);
    }

    public double useReserve(double amount) {
        return useReserve(amount,true);
    }

    private double useEnergy(double amount, boolean callback) {
        double used = amount;

        double consumed = Math.min(energy,amount);
        energy -= consumed; amount -= consumed;
        if (amount == 0) return used;

        if (callback) amount -= useReserve(amount,false);

        if (amount > 0) extractBiomass(amount);
        return used;
    }

    private double useReserve(double amount, boolean callback) {
        double used = amount;

        double consumed = extractReserve(amount);
        amount -= consumed;
        if (amount == 0) return used;

        if (callback) amount -= useEnergy(amount,false);

        if (amount > 0) extractBiomass(amount);
        return used;
    }

    /// Métodos de almacenamiento y extracción
    private double extractReserve(double amount) {
        double biomassDensity = reserve.density();

        double biomassRequired = amount / biomassDensity;
        double biomassExtracted = Math.min(reserve.amount(),biomassRequired);
        reserve.decrease(biomassExtracted);

        return biomassExtracted * biomassDensity;
    }

    private void extractBiomass(double amount) {
        double biomassDensity = biomass.density();

        double biomassRequired = amount / biomassDensity;
        double biomassExtracted = Math.min(availableBiomass(),biomassRequired);
        biomass.decrease(biomassExtracted);
        amount -= biomassExtracted * biomassDensity;

        if (amount > 0) receiveDamage(amount);
    }

    public void addEnergy(double amount) {
        double added = Math.min(genome.get(Gen.MAX_ENERGY) - energy, amount);
        energy += added; amount -= added;
        if (amount == 0) return;

        double biomassAmount = amount / genome.getNorm(Gen.BIOMASS_DENSITY);
        added = Math.min(genome.get(Gen.MAX_BIOMASS) - biomass.amount(), biomassAmount);
        biomass.increase(added); biomassAmount -= added;

        reserve.increase(biomassAmount);
    }

    /// Métodos de salud y crecimiento
    public double receiveDamage(double amount) {
        if (amount <= 0) return amount;
        amount = amount * genome.getNorm(Gen.ARMOR) / 100;
        health = Math.max(0, health - amount);
        return amount;
    }

    protected void curation() {
        double percent = energy / genome.get(Gen.MAX_ENERGY);
        if (percent <= 0.7) return;

        double factor = Math.min(genome.get(Gen.CURATION_FACTOR),
                genome.get(Gen.MAX_HEALTH) - health);
        if (!hasEnergy(factor)) return;

        health += useReserve(factor);
    }

    protected void grow() {
        int growFactor = Math.min
                (genome.get(Gen.MATURITY) - growthProgress,
                genome.get(Gen.GROW_FACTOR));
        if (!hasEnergy(growFactor)) return;
        growthProgress += (int) useReserve(growFactor);
    }

    /// Métodos reproductivos
    protected abstract void reproduction();

    public Genome replicateGenes() {
        return genome.replicate();
    }

    /// Otros
    public Biomass getReserve() {
        return reserve;
    }

    public Biomass getBiomass() {
        return biomass;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public abstract boolean caOccupy(Tile tile);

    public abstract void attachToWorld(Tile tile);

    public String getStatus() {
        return String.format(
                "Health: %.1f/%d | Energy: %.0f/%d | Biomass: %.0f | Reserve: %.0f | Growth: %d |Edad: %d | Quota: %.2f",
                health, genome.get(Gen.MAX_HEALTH),
                energy, genome.get(Gen.MAX_ENERGY),
                biomass.amount(),
                reserve.amount(), growthProgress, age, getQuota()
        );
    }
}
