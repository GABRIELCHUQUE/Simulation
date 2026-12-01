package Organismos.Componentes.UtilityAI;

import Organismos.Animal;
import Organismos.Componentes.Genetica.Gen;

public class UtilityPlantNearby implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.PLANT_NEARBY;
    }

    @Override
    public int getWeight(Animal animal, StimulusContext context) {
        if (animal == null || context == null || !animal.canEatPlants() || !context.plantSeen()) return -1;
        double need = 1.0 - animal.getEnergyProp();
        double relevance = 0.15 + 0.85 * need;
        return Stimulus.clamp((int) Math.round(animal.getGen(Gen.REACT_TO_P_NEED) * relevance));
    }
}
