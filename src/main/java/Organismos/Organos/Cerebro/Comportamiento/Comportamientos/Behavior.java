package Organismos.Organos.Cerebro.Comportamiento.Comportamientos;

import Organismos.Animal;
import Organismos.Lifeform;

import java.util.List;

public interface Behavior {
    default void execute(Animal animal, List<Lifeform> others) {
        animal.progressAwakeTime();
    }
}
