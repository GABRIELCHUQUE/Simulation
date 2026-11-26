package Organismos.Organos.Cerebro;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Componentes.Comportamientos.Behavior;
import Organismos.Componentes.UtilityAI.Stimulus;

import java.util.Map;

public final class Brain {
    /// Atributos
    private final Map<Stimulus, Behavior> behaviors;

    private final Context context = new Context();
    private final Perception perception = new Perception();
    private final Status status = new Status();

    /// Constructor
    public Brain(Map<Stimulus, Behavior> behaviors) {
        this.behaviors = behaviors;
    }

    /// Métodos de comportamiento
    public Behavior getBehavior(Animal animal) {
        return behaviors.get(status.maximumPriority(animal));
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
        context.setArea(null);
    }

    public void updateLifeforms(Tile[] area) {
        context.setLifeforms(perception
                .lifeforms(area));
    }

}
