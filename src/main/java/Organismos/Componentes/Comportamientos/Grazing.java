package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;

import java.util.List;
/** Busca una planta viva con biomasa disponible y la cosecha o se aproxima a ella. */
public class Grazing implements Behavior {
    @Override
    public void execute(Tile[] area, Animal animal) {
        if (area == null || animal == null || !animal.canEatPlants()
                || animal.getStomachRemainingCapacity() <= 0.01) return;

        Tile current = animal.getCurrentTile();
        if (current == null) return;

        Tile target = closestFoodTile(area,current);
        if (target == null) {animal.moveRandomly(area); return;}

        int distance = distance(current,target);
        Plant food = target.getSoil();

        if (distance <= 1) animal.consumeFromLifeform(food);
        else animal.moveRandomly(area);
    }

    public int closestFoodDistance(Tile[] area, Tile current) {
        Tile target = closestFoodTile(area, current);
        return target == null ? Integer.MAX_VALUE : distance(current, target);
    }

    private Tile closestFoodTile(Tile[] area, Tile current) {
        if (area == null || current == null) return null;

        Tile closest = null; int distance = Integer.MAX_VALUE;

        for (Tile tile : area) {
            if (tile == null) continue;
            Plant plant = tile.getSoil();
            if (plant == null || plant.getBiomass().amount() <= 0.05) continue;

            int auxDistance = distance(current,tile);
            if (auxDistance >= distance) continue;
            distance = auxDistance; closest = tile;
        } return closest;
    }

    private int distance(Tile a, Tile b) {
        return Math.max(Math.abs(a.getRow() - b.getRow()), Math.abs(a.getCol() - b.getCol()));
    }
}

/*
if (distance <= 1) {
            animal.consumeFromLifeform(food);
            // Si el recurso quedó agotado, la siguiente decisión buscará otra planta.
            if (food.getBiomass().amount() <= 0.05 && food.getReserve().amount() <= 0.05) {
                animal.moveRandomly(area);
            }
        } else {
            animal.moveToward(target);
        }
 */


