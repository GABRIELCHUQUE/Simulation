package Organismos.Vegetal.Reproduccion;

import Algoritmos.Randomizer;
import Estructuras.Generales.GraphNode;
import Estructuras.Plantas.Root;
import Estructuras.Plantas.RootSystem;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;

import Organismos.Componentes.Genetica.Genome;
import Organismos.Plant;

import java.util.HashSet;
import java.util.Set;

public class Fragmentation implements ReproducePlStrategy {
    @Override
    public boolean reproduction(Plant plant) {
        RootSystem rootSystem = fragmentBranch(plant.getRootSystem());
        if (rootSystem == null) return false;

        Genome genome = plant.replicateGenes();

        Plant descendant = new Plant(genome,plant.getSpecies(),genome
                .birthBiomass(plant),rootSystem);

        descendant.addEnergy(genome
                .birthEnergy(plant));

        Tile tile = rootSystem.getLocation();
        World.getWorld().insertLifeform(descendant,
                tile.getRow(),tile.getCol());

        return true;
    }

    /// Métodos de fragmentación
    public RootSystem fragmentBranch(RootSystem system) {
        Root root = fragmentCandidate(system);
        if (root == null) return null;

        RootSystem newBranch = new RootSystem();
        Tile location = system.getLocation(root);
        newBranch.addCentralNode(root,location);
        system.removeNode(root);
        return newBranch;
    }

    private Root fragmentCandidate(RootSystem system) {
        if (system.size() <= 3) return null;
        Set<Root> roots = new HashSet<>();
        for (GraphNode node: system.keySet()) {
            if (!(node instanceof Root aux)) continue;
            if (aux.getConnections().size() != 1) continue;
            if (aux == system.getRoot()) continue;
            roots.add(aux);
        } return Randomizer.choose(roots);
    }
}
