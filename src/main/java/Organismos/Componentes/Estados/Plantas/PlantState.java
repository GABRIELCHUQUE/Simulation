package Organismos.Componentes.Estados.Plantas;

import Mundo.Fisico.World;
import Organismos.Componentes.Estados.LifeformsStates;
import Organismos.Plant;

public interface PlantState {
    default void turn(Plant plant) {
        if (plant.executeTurn()) {
            plant.setState(LifeformsStates.PLANT_IS_DEAD);
            World.getWorld().recordPlantDead(plant);
        }
    }

    void metabolism(Plant plant);

    void photosynthesis(Plant plant);
}
