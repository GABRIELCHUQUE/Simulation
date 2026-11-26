package Organismos.Componentes.UtilityAI;

import Organismos.Animal;
import Organismos.Componentes.Genetica.Gen;

public class UtilityNoReaction implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.NO_REACTION;
    }

    @Override
    public int getWeight(Animal animal) {
        return animal.getGen(Gen.DO_NOTHING_NEED);
    }
}
