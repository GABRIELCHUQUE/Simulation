package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

public class UtilityHunger implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.HUNGER;
    }

    @Override
    public int getWeight(Animal animal, StimulusContext context) {
        if (animal == null) return -1;
        double energyUrgency = 1.0 - clamp(animal.getEnergyProp());
        double stomachRelief = clamp(animal.getStomachProp());
        double urgency = 0.90 * energyUrgency + 0.10 * energyUrgency * (1.0 - stomachRelief);
        return Stimulus.clamp((int) Math.round(1000.0 * urgency));
    }

    private double clamp(double value) {
        return Math.max(0.0, Math.min(1.0, value));
    }
}
