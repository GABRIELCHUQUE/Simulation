package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Organismos.Animal;

/** Acción ejecutable por un animal a partir del área que percibe. */
@FunctionalInterface
public interface Behavior {
    Behavior NO_OP = (area, animal) -> { };

    void execute(Tile[] area, Animal animal);
}

