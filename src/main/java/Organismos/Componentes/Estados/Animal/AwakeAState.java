package Organismos.Componentes.Estados.Animal;

import Organismos.Animal;

public class AwakeAState implements AnimalState {
    @Override
    public void metabolism(Animal animal) {
        animal.useEnergy(animal.getQuota());
    }
}
