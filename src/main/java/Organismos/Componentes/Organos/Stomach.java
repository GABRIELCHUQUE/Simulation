package Organismos.Componentes.Organos;

import Organismos.Componentes.Biomass;

import java.util.ArrayList;
import java.util.List;

/** Almacén digestivo con capacidad limitada y digestión progresiva. */
public final class Stomach {
    /// Atributos
    private final List<Biomass> content = new ArrayList<>();

    private double total;
    private final double capacity;
    private final double digestionRate;

    /// Constructor
    public Stomach(double capacity, double digestionRate) {
        this.total = 0;
        this.capacity = capacity;
        this.digestionRate = digestionRate;
    }

    /// Métodos
    /** Digestion devuelve la energía liberada durante este turno. */
    public double process() {
        double toDigest = digestionRate; double releasedEnergy = 0;
        for (int index = 0; index < content.size() && toDigest > 1.0e-9;) {
            Biomass portion = content.get(index);
            Biomass digested = portion.extract(toDigest);
            releasedEnergy += digested.energy();
            total = Math.max(0.0, total - digested.amount());
            toDigest -= digested.amount();
            if (portion.amount() <= 1.0e-9) content.remove(index);
            else index++;
        } return releasedEnergy;
    }

    /** Añade como máximo el espacio disponible y devuelve la biomasa aceptada. */
    public double ingest(Biomass biomass) {
        if (biomass == null || biomass.amount() <= 0) return 0;
        double accepted = Math.min(getRemainingCapacity(), biomass.amount());
        if (accepted <= 0) return 0;
        content.add(biomass.extract(accepted));
        total += accepted;
        return accepted;
    }

    public double getUsedCapacity() {
        return Math.max(0.0, Math.min(1.0, total / capacity));
    }

    public double getRemainingCapacity() {
        return Math.max(0.0, capacity - total);
    }

    public boolean isEmpty() {
        return total <= 1.0e-9;
    }
}
