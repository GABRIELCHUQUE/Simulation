package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

public class UtilityThreatNearby implements UtilityAI {
    @Override
    public Stimulus getStimulus() {
        return Stimulus.THREAT_NEARBY;
    }

    @Override
    public int getWeight(Animal animal, StimulusContext context) {
        if (animal == null || context == null || animal.isCarnivore()) return -1;
        int distance = context.nearestPredatorDistance(animal);
        if (distance == Integer.MAX_VALUE) return -1;

        if (distance > 3) return -1;
        int urgency = distance <= 1 ? 1000 : distance == 2 ? 960 : 900;
        return Math.min(1000, urgency + (int) Math.round((1.0 - animal.getHealthProp()) * 80));
    }
}
