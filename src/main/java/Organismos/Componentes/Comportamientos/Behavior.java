package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Organismos.Animal;

@FunctionalInterface
public interface Behavior {
    Behavior NO_OP = (area, animal) -> { };

    void execute(Tile[] area, Animal animal);
}

