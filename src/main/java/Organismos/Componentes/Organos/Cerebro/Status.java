package Organismos.Componentes.Organos.Cerebro;

import Organismos.Animal;
import Organismos.Componentes.UtilityAI.*;

import java.util.List;

public final class Status {
    private static final List<UtilityAI> INTERNAL = List.of(
            new UtilityNoReaction(),
            new UtilityReproduce(),
            new UtilitySleep(),
            new UtilityHunger()
    );

    public Stimulus maximumPriority(Animal animal) {
        UtilityAI dominant = INTERNAL.get(0);
        int weight = -1;

        for (UtilityAI utility : INTERNAL) {
            int auxWeight = utility.getWeight(animal);

            if (auxWeight > weight) {
                weight = auxWeight;
                dominant = utility;
            }
        }

        return dominant.getStimulus();
    }
}
