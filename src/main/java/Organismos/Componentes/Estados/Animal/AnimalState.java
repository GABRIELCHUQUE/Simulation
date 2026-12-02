package Organismos.Componentes.Estados.Animal;

import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Componentes.Estados.LifeformsStates;

public interface AnimalState {
    default void turn(Animal animal) {
        if (animal.executeTurn()) {
            animal.setState(LifeformsStates.ANIMAL_IS_DEAD);
            World.getWorld().recordAnimalDead(animal);
        }
    }

    void metabolism(Animal animal);
}
