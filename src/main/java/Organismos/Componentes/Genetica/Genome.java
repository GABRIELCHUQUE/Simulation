package Organismos.Componentes.Genetica;

import Algoritmos.Randomizer;
import Algoritmos.Replicator;
import Organismos.Componentes.Biomass;
import Mundo.Configuracion.Parameters;
import Organismos.Lifeform;

import java.util.HashMap;
import java.util.Map;

public record Genome(Map<Gen, Integer> genes) implements Replicator<Genome> {
    /// Constructor
    public Genome(Map<Gen, Integer> genes) {
        if (genes == null || genes.isEmpty()) throw new IllegalArgumentException("El genoma no puede estar vacío");
        this.genes = new HashMap<>();
        for (Map.Entry<Gen, Integer> entry : genes.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("El genoma contiene una entrada nula");
            }
            this.genes.put(entry.getKey(), entry.getKey().clamp(entry.getValue()));
        }
    }

    @Override
    public Genome replicate() {
        Map<Gen, Integer> copy = new HashMap<>();

        for (Gen gen : genes.keySet()) {
            int value = genes.get(gen);
            if (Randomizer.probability(Parameters.MUTATION_CHANCE))
                value += Randomizer.randomRange(-2, 2);
            copy.put(gen, gen.clamp(value));
        }

        return new Genome(copy);
    }

    /// Métodos
    public int get(Gen gen) {
        Integer value = genes.get(gen);
        return value == null ? gen.defaultValue() : value;
    }

    @Override
    public Map<Gen, Integer> genes() {
        return new HashMap<>(genes);
    }

    public double getNorm(Gen gen) {
        return gen.normalize(get(gen));


    }

    public Genome combine(Genome other) {
        if (!genes.keySet().equals(other.genes.keySet()))
            throw new IllegalArgumentException("ERROR GENETICO");

        Map<Gen, Integer> newest = new HashMap<>();

        for (Gen gen : genes.keySet()) {
            int value = Randomizer.probability(0.5) ?
                    genes.get(gen) : other.genes.get(gen);
            if (Randomizer.probability(Parameters.MUTATION_CHANCE))
                value += Randomizer.randomRange(-5, 5);
            newest.put(gen, gen.clamp(value));
        }

        return new Genome(newest);
    }

    /// Espécificos
    public double stomachCapacity() {
        return Math.max(1.0, genes.get(Gen.MAX_BIOMASS) * getNorm(Gen.STOMACH_BIOMASS));
    }

    public Biomass birthBiomass(Lifeform lifeform) {
        double density = Math.max(0.01, getNorm(Gen.BIOMASS_DENSITY));
        double desiredAmount = genes.get(Gen.MAX_BIOMASS) * getNorm(Gen.BIRTH_BIOMASS_RATIO);
        double paidEnergy = lifeform.useReserve(desiredAmount * density);
        return new Biomass(Math.min(desiredAmount, paidEnergy / density), density);
    }

    public int birthEnergy(Lifeform lifeform) {
        return (int) lifeform.useReserve(genes
                .get(Gen.MAX_ENERGY));
    }
}
