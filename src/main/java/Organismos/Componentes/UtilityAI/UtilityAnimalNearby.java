package Organismos.Componentes.UtilityAI;

import Organismos.Animal;
import Organismos.Componentes.Genetica.Gen;

public class UtilityAnimalNearby implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.ANIMAL_NEARBY;
    }

    @Override
    public int getWeight(Animal animal, StimulusContext context) {
        if (animal == null || context == null || !animal.canHunt() || !context.preySeen(animal)) return -1;
        if (context.corpseSeen(animal)) return 1000;
        double need = 1.0 - animal.getEnergyProp();
        double relevance = 0.15 + 0.85 * need;
        return Stimulus.clamp((int) Math.round(animal.getGen(Gen.REACT_TO_A_NEED) * relevance));
    }
}

