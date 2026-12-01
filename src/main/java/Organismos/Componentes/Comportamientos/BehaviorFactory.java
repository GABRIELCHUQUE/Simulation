package Organismos.Componentes.Comportamientos;

import Organismos.Componentes.UtilityAI.Stimulus;

import java.util.EnumMap;
import java.util.Map;

/** Construye las acciones disponibles según la dieta normalizada del genoma. */
public final class BehaviorFactory {
    private BehaviorFactory() { }

    public static Map<Stimulus, Behavior> defaultBehaviors() {
        return defaultBehaviors(5.0);
    }

    public static Map<Stimulus, Behavior> defaultBehaviors(double dietValue) {
        Map<Stimulus, Behavior> behaviors = new EnumMap<>(Stimulus.class);

        Behavior feedingBehavior;

        if (dietValue > 7.5) feedingBehavior = AnimalBehaviors.HUNT;
        else if (dietValue > 2.5) feedingBehavior = AnimalBehaviors.FORAGE;
        else feedingBehavior = AnimalBehaviors.GRAZING;

        behaviors.put(Stimulus.HUNGER, feedingBehavior);
        behaviors.put(Stimulus.SLEEPINESS, AnimalBehaviors.REST);
        behaviors.put(Stimulus.REPRODUCTION, AnimalBehaviors.MATING);
        behaviors.put(Stimulus.NO_REACTION, AnimalBehaviors.EXPLORE);
        behaviors.put(Stimulus.PLANT_NEARBY, AnimalBehaviors.GRAZING);
        behaviors.put(Stimulus.ANIMAL_NEARBY, AnimalBehaviors.HUNT);
        behaviors.put(Stimulus.THREAT_NEARBY, AnimalBehaviors.FLEE);

        return behaviors;
    }
}
