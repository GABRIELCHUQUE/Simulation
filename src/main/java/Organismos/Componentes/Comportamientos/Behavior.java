package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Organismos.Animal;

public interface Behavior {
    default void execute(Tile[] area, Animal me) {
        me.advanceAwakeTime();
        me.reduceReproductionCooldown();
    };
}
