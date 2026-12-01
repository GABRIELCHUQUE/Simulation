package Organismos.Componentes.Organos.Cerebro;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Componentes.Comportamientos.Behavior;
import Organismos.Componentes.UtilityAI.Stimulus;
import Organismos.Componentes.UtilityAI.UtilityDecision;
import Organismos.Lifeform;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class Brain {
    /// Atributos
    private final Map<Stimulus, Behavior> behaviors;

    private final Context context = new Context();
    private final Perception perception = new Perception();
    private final Status status = new Status();

    private UtilityDecision lastDecision;

    /// Constructor
    public Brain(Map<Stimulus, Behavior> behaviors) {
        Objects.requireNonNull(behaviors, "behaviors no puede ser null");
        this.behaviors = new EnumMap<>(Stimulus.class);
        this.behaviors.putAll(behaviors);
    }

    /// Métodos de comportamiento
    public UtilityDecision decide(Animal animal) {
        lastDecision = status.evaluate(animal, context);
        return lastDecision;
    }

    public Behavior getBehavior(Animal animal) {
        Stimulus stimulus = decide(animal).selectedStimulus();
        return behaviors.getOrDefault(stimulus, Behavior.NO_OP);
    }

    /// Métodos de contexto
    public Tile[] myContext(World world, Tile origin, int radius) {
        Tile[] area = context.getArea();

        if (area == null) {
            area = perception.nearby(world, origin, radius);
            context.setArea(area);
            return area;
        }

        return area;
    }

    public void lostContext() {
        context.clear();
    }

    public void updateLifeforms(Tile[] area, Animal me) {
        perception.lifeforms(area,context.getLifeforms(),me);
    }

    public Set<Lifeform> getLifeforms() {
        return context.getLifeforms();
    }

    public UtilityDecision getLastDecision() {
        return lastDecision;
    }
}
