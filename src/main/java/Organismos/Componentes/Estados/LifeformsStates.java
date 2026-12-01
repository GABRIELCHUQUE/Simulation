package Organismos.Componentes.Estados;

import Organismos.Componentes.Estados.Animal.AnimalState;
import Organismos.Componentes.Estados.Animal.AsleepAState;
import Organismos.Componentes.Estados.Animal.AwakeAState;
import Organismos.Componentes.Estados.Animal.DeadAState;
import Organismos.Componentes.Estados.Plantas.DayPState;
import Organismos.Componentes.Estados.Plantas.DeadPState;
import Organismos.Componentes.Estados.Plantas.NightPState;
import Organismos.Componentes.Estados.Plantas.PlantState;

public final class LifeformsStates {
    public static PlantState PLANT_IN_DAY = new DayPState();
    public static PlantState PLANT_IN_NIGHT = new NightPState();
    public static PlantState PLANT_IS_DEAD = new DeadPState();

    public static AnimalState ANIMAL_AWAKE = new AwakeAState();
    public static AnimalState ANIMAL_ASLEEP = new AsleepAState();
    public static AnimalState ANIMAL_IS_DEAD = new DeadAState();
}
