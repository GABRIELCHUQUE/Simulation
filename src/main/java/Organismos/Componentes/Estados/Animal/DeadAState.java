package Organismos.Componentes.Estados.Animal;

import Mundo.Fisico.World;
import Mundo.Poblacion.CorpsesManager;
import Organismos.Animal;

public class DeadAState implements AnimalState {
    @Override
    public void turn(Animal animal) {
        World world = World.getWorld();

        CorpsesManager corpsesManager = world.getCorpsesManager();

        corpsesManager.decompose(animal);
        if (corpsesManager.decomposed(animal))
            world.getPopManager().unregister(animal);
    }

    @Override
    public void metabolism(Animal animal) {}
}
