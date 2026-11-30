package Organismos.Componentes.Estados.Plantas;

import Mundo.Fisico.World;
import Organismos.Componentes.Estados.LifeformsStates;
import Organismos.Plant;

public class NightPState implements PlantState {
    @Override
    public void metabolism(Plant plant) {
        plant.useReserve(plant.getQuota());
    }

    @Override
    public void photosynthesis(Plant plant) {
        World world = World.getWorld();
        if (world.hasLight()) {
            plant.setState(LifeformsStates.PLANT_IN_DAY);
            plant.photosynthesis();
        }
    }
}
