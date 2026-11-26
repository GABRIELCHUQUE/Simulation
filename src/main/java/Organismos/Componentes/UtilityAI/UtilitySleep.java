package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

public class UtilitySleep implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.SLEEPINESS;
    }

    @Override
    public int getWeight(Animal animal) {
        return (int) (1000 * Math.pow((animal.getAwakeTimeProp()),3));
    }
}
