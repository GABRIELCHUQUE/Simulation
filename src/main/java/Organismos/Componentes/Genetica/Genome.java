package Organismos.Componentes.Genetica;

import Algoritmos.Randomizer;
import Organismos.Componentes.Biomass;
import Mundo.Configuracion.Parameters;
import Organismos.Lifeform;

import java.util.HashMap;
import java.util.Map;

public final class Genome {
    /// Atributos
    private final Map<Gen,Integer> genes;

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

    public Genome replicate() {
        Map<Gen,Integer> copy = new HashMap<>();

        for (Gen gen: genes.keySet()) {
            int value = genes.get(gen);
            if (Randomizer.probability(Parameters.MUTATION_CHANCE))
                value += Randomizer.randomRange(-1,1);
            copy.put(gen,gen.clamp(value));
        }

        return new Genome(copy);
    }

    /// Métodos
    public int get(Gen gen) {
        Integer value = genes.get(gen);
        return value == null ? gen.defaultValue() : value;
    }

    public Map<Gen, Integer> getGenes() {
        return new HashMap<>(genes);
    }

    public double getNorm(Gen gen) {
        return gen.normalize(get(gen));


    }

    public Genome combine(Genome other) {
        if (!genes.keySet().equals(other.genes.keySet()))
            throw new IllegalArgumentException("ERROR GENETICO");

        Map<Gen,Integer> newest = new HashMap<>();

        for (Gen gen: genes.keySet()) {
            int value = Randomizer.probability(0.5) ?
                    genes.get(gen) : other.genes.get(gen);
            if (Randomizer.probability(Parameters.MUTATION_CHANCE))
                value += Randomizer.randomRange(-5,5);
            newest.put(gen,gen.clamp(value));
        }

        return new Genome(newest);
    }

    /// Espécificos
    public double stomachCapacity() {
        // La capacidad digestiva no debe volver a multiplicarse por la biomasa mínima.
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
