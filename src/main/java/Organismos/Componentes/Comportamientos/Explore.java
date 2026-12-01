package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Organismos.Animal;

/** Desplaza al animal a una casilla terrestre vecina disponible. */
public class Explore implements Behavior{
    @Override
    public void execute(Tile[] area, Animal animal) {
        if (animal != null) {
            animal.moveRandomly(area);
        }
    }
}
