package Organismos.Organos;

import Organismos.Componentes.Biomass;

import java.util.HashSet;
import java.util.Set;

public final class Stomach {
    /// Atributos
    private final Set<Biomass> content;

    private double total;
    private final double capacity;
    private final double digestionRate;

    /// Constructor
    public Stomach(double capacity, double digestionRate) {
        this.content = new HashSet<>();
        this.total = 0;
        this.capacity = capacity;
        this.digestionRate = digestionRate;
    }

    /// Métodos
    public double process() {
        if (content.isEmpty()) return 0;

        double total = 0;
        double toDigest = digestionRate;

        while (toDigest > 0 && !content.isEmpty()) {
            Biomass selected = content.iterator().next();

            Biomass digested = selected.extract(toDigest);
            if (selected.amount() <= 0) content.remove(selected);
            this.total -= digested.amount();
            toDigest -= digested.amount();

            total += digested.energy();
        }

        return total;
    }

    public void ingest(Biomass biomass) {
        content.add(biomass);
        total += biomass.amount();
    }

    public double getUsedCapacity() {
        return total / capacity;
    }
}
