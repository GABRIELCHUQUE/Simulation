package Taxonomía;

import Algoritmos.NameGenerator;
import Organismos.Componentes.Comportamientos.Behavior;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Componentes.UtilityAI.Stimulus;

import java.util.*;

public class Species {
    /// Estatico
    private static final List<Species> species = new ArrayList<>();

    /// Atributos
    private final Genome genome;
    private final Map<Stimulus, Behavior> behaviors;
    private final Species parent;
    private String name;

    /// Constructor
    public Species(Genome genome, Map<Stimulus, Behavior> behaviors, Species parent) {
        this.genome = genome;
        this.behaviors = behaviors == null
                ? null
                : new EnumMap<>(behaviors);
        this.parent = parent;
        this.name = NameGenerator.generateName();

        species.add(this);
    }

    public Species(Genome genome, Map<Stimulus, Behavior> behaviors) {
        this(genome,behaviors,null);
    }

    /// Getters
    public List<Species> getSpecies() {
        return Collections.unmodifiableList(species);
    }

    public Map<Stimulus, Behavior> getBehaviors() {
        return behaviors;
    }

    public Genome getGenome() {
        return genome;
    }

    public Species getParent() {
        return parent;
    }

    public String getName() {
        return name;
    }

    /// Setters
    public void setName(String name) {
        this.name = name;
    }
}
