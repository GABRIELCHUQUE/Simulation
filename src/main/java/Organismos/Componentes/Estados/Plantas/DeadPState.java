package Organismos.Componentes.Estados.Plantas;

import Mundo.Fisico.World;
import Mundo.Poblacion.CorpsesManager;
import Organismos.Plant;

public class DeadPState implements PlantState {
    @Override
    public void turn(Plant plant) {
        World world = World.getWorld();

        CorpsesManager corpsesManager = world.getCorpsesManager();

        corpsesManager.decompose(plant);
        if (corpsesManager.decomposed(plant))
            world.getPopManager().unregister(plant);
    }

    @Override
    public void metabolism(Plant plant) {}

    @Override
    public void photosynthesis(Plant plant) {}
}
