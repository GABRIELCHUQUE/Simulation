package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Organismos.Animal;
import Organismos.Componentes.Estados.LifeformsStates;

public class Rest implements Behavior {
    @Override
    public void execute(Tile[] area, Animal animal) {
        animal.setState(LifeformsStates.ANIMAL_ASLEEP);
    }
}
