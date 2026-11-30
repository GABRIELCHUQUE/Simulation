package Organismos.Componentes.Estados.Plantas;

import Mundo.Fisico.World;
import Organismos.Componentes.Estados.LifeformsStates;
import Organismos.Plant;

public class DayPState implements PlantState {
    @Override
    public void metabolism(Plant plant) {
        plant.useEnergy(plant.getQuota());
    }

    @Override
    public void photosynthesis(Plant plant) {
        World world = World.getWorld();

        if (!world.hasLight())
        {plant.setState(LifeformsStates.PLANT_IN_NIGHT); return;}

        double energy = plant.photosynthesis
                (world.getLightLv(),plant.collectWater());
        plant.addEnergy(energy);
    }
}
