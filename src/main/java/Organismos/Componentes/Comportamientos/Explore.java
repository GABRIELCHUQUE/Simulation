package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Organismos.Animal;

public class Explore implements Behavior{
    @Override
    public void execute(Tile[] area, Animal animal) {
        if (animal != null) {
            animal.moveRandomly(area);
        }
    }
}
