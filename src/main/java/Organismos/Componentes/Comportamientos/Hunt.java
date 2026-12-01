package Organismos.Componentes.Comportamientos;

import Mundo.Fisico.Tile;
import Mundo.Poblacion.CombatManager;
import Organismos.Animal;
import Organismos.Lifeform;

/** Persigue presas no carnívoras, inicia combates y aprovecha cadáveres cercanos. */
public class Hunt implements Behavior {
    @Override
    public void execute(Tile[] area, Animal animal) {
        if (area == null || animal == null || !animal.canHunt()
                || animal.getStomachRemainingCapacity() <= 0.01) return;

        Tile current = animal.getCurrentTile();
        if (current == null) return;

        Tile target = closestCorpseTile(area,current,animal);
        if (target == null) target = closestLivePreyTile(area, current, animal);
        if (target == null) {animal.moveRandomly(area); return;}

        Animal prey = (Animal) target.getSurface();
        int distance = distance(current, target);
        if (distance <= 1) {
            if (prey.isDead()) animal.consumeFromLifeform(prey);
            else {
                CombatManager.startCombat(animal,prey);
                if (prey.isDead()) animal.consumeFromLifeform(prey);
            }
        } else animal.moveToward(target);

    }

    public int closestPreyDistance(Tile[] area, Tile current, Animal hunter) {
        Tile target = closestPreyTile(area, current, hunter);
        return target == null ? Integer.MAX_VALUE : distance(current, target);
    }

    private Tile closestPreyTile(Tile[] area, Tile current, Animal hunter) {
        Tile corpse = closestCorpseTile(area, current, hunter);
        return corpse != null ? corpse : closestLivePreyTile(area, current, hunter);
    }

    private Tile closestCorpseTile(Tile[] area, Tile current, Animal hunter) {
        Tile closest = null; int distance = Integer.MAX_VALUE;

        for (Lifeform l: hunter.getNearbyLifeforms()) {
            boolean ignore = !(l instanceof Animal) || !l.isDead() || !l.hasEdibleBiomass();
            if (ignore) continue;

            Tile tile = ((Animal) l).getCurrentTile();
            int auxDistance = distance(current, tile);
            if (auxDistance < distance) {
                distance = auxDistance;
                closest = tile;
            }
        } return closest;
    }

    private Tile closestLivePreyTile(Tile[] area, Tile current, Animal hunter) {
        Tile closest = null; int distance = Integer.MAX_VALUE;

        for (Lifeform l: hunter.getNearbyLifeforms()) {
            boolean ignore = (!(l instanceof Animal) || l.isDead()
                    || hunter.getSpecies().equals(l.getSpecies()));
            if (ignore) continue;

            Tile tile = ((Animal) l).getCurrentTile();
            int auxDistance = distance(current,tile);
            if (auxDistance < distance) {
                distance = auxDistance;
                closest = tile;
            }
        } return closest;
    }

    private int distance(Tile a, Tile b) {
        return Math.max(Math.abs(a.getRow() - b.getRow()), Math.abs(a.getCol() - b.getCol()));
    }
}