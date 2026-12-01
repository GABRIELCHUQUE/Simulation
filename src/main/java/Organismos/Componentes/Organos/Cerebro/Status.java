package Organismos.Componentes.Organos.Cerebro;

import Organismos.Animal;
import Organismos.Componentes.UtilityAI.*;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class Status {
    private static final List<UtilityAI> UTILITIES = List.of(
            new UtilityThreatNearby(),
            new UtilitySleep(),
            new UtilityHunger(),
            new UtilityReproduce(),
            new UtilityPlantNearby(),
            new UtilityAnimalNearby(),
            new UtilityNoReaction()
    );

    public UtilityDecision evaluate(Animal animal, StimulusContext context) {
        if (animal == null) throw new IllegalArgumentException("animal no puede ser null");

        Map<Stimulus, Integer> weights = new EnumMap<>(Stimulus.class);
        Stimulus selected = Stimulus.NO_REACTION;
        int highestWeight = Integer.MIN_VALUE;

        for (UtilityAI utility : UTILITIES) {
            int rawWeight = utility.getWeight(animal, context);
            int weight = rawWeight < 0 ? -1 : Stimulus.clamp(rawWeight);
            weights.put(utility.getStimulus(), weight);

            if (weight >= 0 && weight > highestWeight) {
                highestWeight = weight;
                selected = utility.getStimulus();
            }
        }

        if (highestWeight == Integer.MIN_VALUE) {
            highestWeight = 0;
            weights.put(Stimulus.NO_REACTION, 0);
        }

        return new UtilityDecision(selected, highestWeight, weights);
    }

    public Stimulus maximumPriority(Animal animal, StimulusContext context) {
        return evaluate(animal, context).selectedStimulus();
    }
}
