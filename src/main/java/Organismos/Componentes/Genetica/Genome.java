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
        this.genes = genes;
    }

    /// Métodos
    public int get(Gen gen) {
        return genes.get(gen);
    }

    public double getNorm(Gen gen) {
        return gen.normalize(genes.get(gen));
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
        return genes.get(Gen.MAX_BIOMASS)
                * getNorm(Gen.MIN_BIOMASS)
                * getNorm(Gen.STOMACH_BIOMASS);
    }

    public Biomass birthBiomass(Lifeform lifeform) {
        Biomass biomass = new Biomass(genes.get(Gen.MAX_BIOMASS)
                * genes.get(Gen.BIRTH_BIOMASS_RATIO),
                genes.get(Gen.BIOMASS_DENSITY));

        lifeform.useReserve(biomass.energy());

        return biomass;
    }

    public int birthEnergy(Lifeform lifeform) {
        return (int) lifeform.useReserve(genes
                .get(Gen.MAX_ENERGY));
    }
}
