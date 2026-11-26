package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

public class UtilityHunger implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.HUNGER;
    }

    @Override
    public int getWeight(Animal animal) {
        double energyHunger = Math.pow((1 - animal.getEnergyProp()),2);
        double stomachHunger = Math.pow(1.0 - Math.min(1.0,
                Math.max(0, animal.getStomachProp())),2);

        return (int) (1000 * Math.min(1,energyHunger+stomachHunger));
    }
}
