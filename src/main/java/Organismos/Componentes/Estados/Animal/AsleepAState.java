package Organismos.Componentes.Estados.Animal;

import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Componentes.Estados.LifeformsStates;

public class AsleepAState implements AnimalState {
    @Override
    public void turn(Animal animal) {
        if (animal.executeRest()) {
            animal.setState(LifeformsStates.ANIMAL_IS_DEAD);
            World.getWorld().recordAnimalDead(animal);
        }
    }

    @Override
    public void metabolism(Animal animal) {
        animal.useReserve(animal.getQuota() / 8.5);
    }
}
