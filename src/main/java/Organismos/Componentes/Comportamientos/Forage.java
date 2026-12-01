package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Organismos.Animal;

public class Forage implements Behavior {
    @Override
    public void execute(Tile[] area, Animal animal) {
        if (area == null || animal == null) return;
        Tile current = animal.getCurrentTile();
        if (current == null) return;

        int plantDistance = ((Grazing) AnimalBehaviors.GRAZING).closestFoodDistance(area, current);
        int preyDistance = animal.canHunt()
                ? ((Hunt) AnimalBehaviors.HUNT)
                .closestPreyDistance(area, current, animal)
                : Integer.MAX_VALUE;

        if (plantDistance == Integer.MAX_VALUE && preyDistance == Integer.MAX_VALUE) {
            animal.moveRandomly(area);
        } else if (preyDistance < plantDistance - 1) {
            AnimalBehaviors.HUNT.execute(area, animal);
        } else {
            AnimalBehaviors.GRAZING.execute(area, animal);
        }
    }
}
