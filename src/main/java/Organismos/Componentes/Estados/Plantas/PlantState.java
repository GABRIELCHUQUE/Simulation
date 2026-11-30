package Organismos.Componentes.Estados.Plantas;

import Organismos.Componentes.Estados.LifeformsStates;
import Organismos.Plant;

public interface PlantState {
    default void turn(Plant plant) {
        if (plant.executeTurn())
            plant.setState(LifeformsStates.PLANT_IS_DEAD);
    }

    void metabolism(Plant plant);

    void photosynthesis(Plant plant);
}
