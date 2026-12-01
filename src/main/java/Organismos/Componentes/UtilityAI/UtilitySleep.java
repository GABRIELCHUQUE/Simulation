package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

public class UtilitySleep implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.SLEEPINESS;
    }

    @Override
    public int getWeight(Animal animal, StimulusContext context) {
        if (animal == null) return -1;
        double awake = Math.max(0.0, Math.min(1.0, animal.getAwakeTimeProp()));
        return Stimulus.clamp((int) Math.round(1000.0 * Math.pow(awake, 3)));
    }
}

