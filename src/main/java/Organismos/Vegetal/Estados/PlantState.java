package Organismos.Vegetal.Estados;

import Organismos.Plant;

public interface PlantState {
    void metabolism(Plant plant);

    void photosynthesis(Plant plant);
}
