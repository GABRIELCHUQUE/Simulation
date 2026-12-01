package Organismos.Componentes.UtilityAI;

import Organismos.Animal;
import Organismos.Componentes.Genetica.Gen;

public class UtilityReproduce implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.REPRODUCTION;
    }

    @Override
    public int getWeight(Animal animal, StimulusContext context) {
        if (animal == null || context == null || !animal.canReproduce() || !context.mateSeen(animal)) return -1;
        double fitness = Math.min(animal.getEnergyProp(), animal.getHealthProp());
        return Stimulus.clamp((int) Math.round(animal.getGen(Gen.REPRODUCTION_NEED) * fitness));
    }
}
