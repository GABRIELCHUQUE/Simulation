package Organismos.Componentes.Estados.Animal;

import Organismos.Animal;
import Organismos.Componentes.Estados.LifeformsStates;

public interface AnimalState {
    default void turn(Animal animal) {
        if (animal.executeTurn())
            animal.setState(LifeformsStates.ANIMAL_IS_DEAD);
    }

    void metabolism(Animal animal);
}
