package Organismos.Componentes.UtilityAI;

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
