package Taxonomy;

import Algoritmos.NameGenerator;
import Organismos.Componentes.Comportamientos.Behaviors;
import Organismos.Componentes.Genetica.Genome;

import java.util.*;

public class Species {
    /// Estatico
    private static final List<Species> species = new ArrayList<>();

    /// Atributos
    private final Genome genome;
    private final Behaviors behaviors;
    private final Species parent;
    private String name;

    /// Constructor
    public Species(Genome genome, Behaviors behaviors, Species parent) {
        this.genome = genome;
        this.behaviors = behaviors;
        this.parent = parent;
        this.name = NameGenerator.generateName();

        species.add(this);
    }

    public Species(Genome genome, Behaviors behaviors) {
        this(genome,behaviors,null);
    }

    /// Getters
    public List<Species> getSpecies() {
        return Collections.unmodifiableList(species);
    }

    public Behaviors getBehaviors() {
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
