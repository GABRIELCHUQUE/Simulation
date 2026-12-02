package Organismos.Componentes.Comportamientos;

import Algoritmos.Randomizer;
import Mundo.Configuracion.Parameters;
import Mundo.Fisico.Terrain;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Componentes.Templates;
import Organismos.Lifeform;

import java.util.*;

public class Mating implements Behavior {
    @Override
    public void execute(Tile[] area, Animal animal) {
        if (area == null || animal == null || !animal.canReproduce()) return;
        Tile origin = animal.getCurrentTile();
        if (origin == null) return;

        Animal selected = findClosestMate(animal.getNearbyLifeforms(),animal);
        if (selected == null) return;

        int distance = Math.max(Math.abs(selected.getCurrentTile().getRow() - animal.getCurrentTile().getRow()),
                Math.abs(selected.getCurrentTile().getCol() - animal.getCurrentTile().getCol()));
        if (distance > 2) animal.moveToward(selected.getCurrentTile());
        else reproduceAnimals(animal,selected);

    }

    private Animal findClosestMate(Set<Lifeform> candidates, Animal animal) {
        Animal mate = null; int distance = Integer.MAX_VALUE;

        for (Lifeform l: candidates) {
            if (!(l instanceof Animal) || l.isDead() || l.isGrowing() || !animal.canMateWith((Animal) l))
                continue;

            Tile tile = ((Animal) l).getCurrentTile();
            int auxDistance = Math.max(Math.abs(tile.getRow() - animal.getCurrentTile().getRow()),
                    Math.abs(tile.getCol() - animal.getCurrentTile().getCol()));
            if (auxDistance < distance) {
                mate = (Animal) l;
                distance = auxDistance;
            }

        } return mate;
    }

    private void reproduceAnimals(Animal a, Animal b) {
        if (!a.canMateWith(b)) return;

        World world = World.getWorld();

        Tile aTile = a.getCurrentTile();
        Tile bTile = b.getCurrentTile();

        if (aTile == null ||bTile == null) return;

        Tile birthTile = findBirthSite(world, aTile, bTile);
        if (birthTile == null) return;

        Animal offspring = createOffspring(a, b);
        if (!world.canAddAnimal(offspring)) return;

        if (!world.insertLifeform(offspring, birthTile.getRow(), birthTile.getCol()))
            return;

        double cost = a.getGenome().get(Gen.MAX_ENERGY)
                * Parameters.MATING_ENERGY_COST_FACTOR;

        a.useEnergy(cost); b.useEnergy(cost);
        a.finishReproduction(); b.finishReproduction();
        world.recordBirth(offspring);
    }

    private Animal createOffspring(Animal a, Animal b) {
        Genome childGenome = a.getGenome().combine(b.getGenome());
        double dietValue = childGenome.getNorm(Gen.DIET);

        Behaviors behaviors;

        if (dietValue > 7.5) behaviors = Templates.carnivoreBehaviors(a.replicateBehaviors());
        else if (dietValue > 2.5) behaviors = Templates.omnivoreBehaviors(a.replicateBehaviors());
        else behaviors = Templates.herbivoreBehaviors(a.replicateBehaviors());

        Animal offspring = new Animal(a.getSpecies(),childGenome,behaviors);

        offspring.initializeNewborn(Parameters.OFFSPRING_INITIAL_ENERGY_FACTOR,
                0.45);

        return offspring;
    }

    private Tile findBirthSite(World world, Tile aTile, Tile bTile) {
        Set<Tile> birthSites = new HashSet<>();
        addBirthSites(world.getNeighborTiles(aTile.getRow(),
                aTile.getCol(), 1), birthSites);
        addBirthSites(world.getNeighborTiles(bTile.getRow(),
                bTile.getCol(), 1), birthSites);
        return Randomizer.choose(new ArrayList<>(birthSites));
    }

    private void addBirthSites(Tile[] candidates, Set<Tile> birthSites) {
        if (candidates == null) return;

        for (Tile tile : candidates) {
            if (tile == null) continue;
            if (tile.getTypeofTerrain() != Terrain.EARTH || tile.getSurface() != null)
                continue;
            birthSites.add(tile);
        }
    }
}
