package Organismos.Componentes.UtilityAI;

import Organismos.Animal;
import Organismos.Componentes.Genetica.Gen;

public class UtilityReproduce implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.REPRODUCTION;
    }

    @Override
    public int getWeight(Animal animal) {
        if (animal.canReproduce())
            return animal.getGen(Gen.REPRODUCTION_NEED);
        return -1;
    }
}
