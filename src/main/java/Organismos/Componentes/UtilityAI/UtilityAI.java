package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

public interface UtilityAI {
    Stimulus getStimulus();

    int getWeight(Animal animal, StimulusContext context);
}
