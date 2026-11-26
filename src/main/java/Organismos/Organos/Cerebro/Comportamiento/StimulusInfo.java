package Organismos.Organos.Cerebro.Comportamiento;

import Organismos.Organos.Cerebro.Comportamiento.Comportamientos.Behavior;

public class StimulusInfo {
    /// Atributos
    private final Behavior behavior;
    private int weight;

    /// Constructor
    public StimulusInfo(Behavior behavior, int weight) {
        this.behavior = behavior;
        this.weight = weight;
    }

    /// Getter
    public Behavior getBehavior() {
        return behavior;
    }

    public int getWeight() {
        return weight;
    }

    /// Setter
    public void setWeight(int weight) {
        this.weight = weight;
    }
}
