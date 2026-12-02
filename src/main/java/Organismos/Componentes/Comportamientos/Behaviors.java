package Organismos.Componentes.Comportamientos;

import Algoritmos.Randomizer;
import Algoritmos.Replicator;
import Mundo.Configuracion.Parameters;
import Organismos.Componentes.UtilityAI.Stimulus;

import java.util.EnumMap;
import java.util.Map;

public record Behaviors(Map<Stimulus, Behavior> behaviors) implements Replicator<Behaviors> {
    public void put(Stimulus stimulus, Behavior behavior) {
        behaviors.put(stimulus,behavior);
    }

    @Override
    public Behaviors replicate() {
        Map<Stimulus, Behavior> offspring = new EnumMap<>(Stimulus.class);

        for (Map.Entry<Stimulus, Behavior> entry : behaviors.entrySet()) {
            Stimulus stimulus = entry.getKey();
            Behavior inherited = entry.getValue();

            Behavior behavior = Randomizer.probability(
                    Parameters.BEHAVIOR_MUTATION_CHANCE
            ) ? randomBehavior(stimulus) : inherited;

            offspring.put(stimulus, behavior);
        }

        return new Behaviors(offspring);
    }

    private static Behavior randomBehavior(Stimulus stimulus) {
        return switch (stimulus) {
            case SLEEPINESS -> AnimalBehaviors.REST;
            case REPRODUCTION -> AnimalBehaviors.MATING;
            case NO_REACTION -> AnimalBehaviors.EXPLORE;
            case THREAT_NEARBY -> AnimalBehaviors.FLEE;

            case PLANT_NEARBY, ANIMAL_NEARBY -> Randomizer.randomOf(
                    AnimalBehaviors.EXPLORE, AnimalBehaviors.FLEE,
                    AnimalBehaviors.MATING, AnimalBehaviors.REST);

            default -> Behavior.NO_OP;
        };
    }
}
