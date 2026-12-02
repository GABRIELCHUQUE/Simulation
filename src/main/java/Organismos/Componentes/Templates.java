package Organismos.Componentes;

import Organismos.Componentes.Comportamientos.BehaviorFactory;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;
import Taxonomía.Species;

import java.util.HashMap;
import java.util.Map;

public final class Templates {
    public static Map<Gen,Integer> lucaTemplate() {
        Map<Gen,Integer> LUCA = new HashMap<>();
        LUCA.put(Gen.MAX_BIOMASS, 20);
        LUCA.put(Gen.MIN_BIOMASS, 20);
        LUCA.put(Gen.MAX_ENERGY, 20);
        LUCA.put(Gen.MAX_HEALTH, 50);

        LUCA.put(Gen.BIOMASS_DENSITY, 20);
        LUCA.put(Gen.QUOTA_ENERGY, 10);
        LUCA.put(Gen.CURATION_FACTOR, 1);

        LUCA.put(Gen.ARMOR,100);

        LUCA.put(Gen.BIRTH_BIOMASS_RATIO, 35);
        LUCA.put(Gen.MATURITY, 30);
        LUCA.put(Gen.GROW_FACTOR, 1);
        LUCA.put(Gen.OLD_AGE_START, 80);
        return LUCA;
    }

    public static Map<Gen,Integer> plantTemplate() {
        Map<Gen,Integer> plantGenes = lucaTemplate();
        plantGenes.put(Gen.QUOTA_WATER,1);
        plantGenes.put(Gen.PHOTO_EFFICIENCY,4);
        plantGenes.put(Gen.LIGHT_RESISTANCE,140);
        plantGenes.put(Gen.RESISTANCE_WATER,100);
        return plantGenes;
    }

    public static Map<Gen,Integer> animalTemplate() {
        Map<Gen,Integer> animalGenes = lucaTemplate();
        animalGenes.put(Gen.MAX_ENERGY, 50);
        animalGenes.put(Gen.MAX_BIOMASS, 30);
        animalGenes.put(Gen.MAX_AWAKE_TIME, 12);
        animalGenes.put(Gen.DIGESTION_COST, 2);
        animalGenes.put(Gen.DIGESTION_RATE, 20);
        animalGenes.put(Gen.STOMACH_BIOMASS, 20);

        animalGenes.put(Gen.DIET, 200);
        animalGenes.put(Gen.JAW_STRENGTH, 15);
        animalGenes.put(Gen.VISION_RADIUS, 80);
        animalGenes.put(Gen.MOVEMENT_POINTS, 1);

        animalGenes.put(Gen.REPRODUCTION_NEED,400);
        animalGenes.put(Gen.DO_NOTHING_NEED,200);
        animalGenes.put(Gen.REACT_TO_P_NEED,100);
        animalGenes.put(Gen.REACT_TO_A_NEED,100);
        return animalGenes;
    }

    public static Map<Gen, Integer> carnivoreTemplate() {
        Map<Gen, Integer> carnivoreGenes = animalTemplate();

        carnivoreGenes.put(Gen.MAX_ENERGY, 60);
        carnivoreGenes.put(Gen.MAX_BIOMASS, 35);
        carnivoreGenes.put(Gen.MAX_HEALTH, 60);

        carnivoreGenes.put(Gen.DIET, 900);
        carnivoreGenes.put(Gen.JAW_STRENGTH, 40);
        carnivoreGenes.put(Gen.DIGESTION_COST, 3);
        carnivoreGenes.put(Gen.DIGESTION_RATE, 40);
        carnivoreGenes.put(Gen.STOMACH_BIOMASS, 85);

        carnivoreGenes.put(Gen.VISION_RADIUS, 120);
        carnivoreGenes.put(Gen.MOVEMENT_POINTS, 2);

        carnivoreGenes.put(Gen.REACT_TO_A_NEED, 300);
        carnivoreGenes.put(Gen.REACT_TO_P_NEED, 100);
        carnivoreGenes.put(Gen.DO_NOTHING_NEED, 100);
        carnivoreGenes.put(Gen.REPRODUCTION_NEED, 400);

        return carnivoreGenes;
    }

    public static Map<Gen, Integer> omnivoreTemplate() {
        Map<Gen, Integer> omnivoreGenes = animalTemplate();

        omnivoreGenes.put(Gen.MAX_ENERGY, 55);
        omnivoreGenes.put(Gen.MAX_BIOMASS, 32);
        omnivoreGenes.put(Gen.MAX_HEALTH, 50);

        omnivoreGenes.put(Gen.DIET, 500);
        omnivoreGenes.put(Gen.JAW_STRENGTH, 25);
        omnivoreGenes.put(Gen.DIGESTION_COST, 2);
        omnivoreGenes.put(Gen.DIGESTION_RATE, 30);
        omnivoreGenes.put(Gen.STOMACH_BIOMASS, 50);

        omnivoreGenes.put(Gen.VISION_RADIUS, 100);
        omnivoreGenes.put(Gen.MOVEMENT_POINTS, 1);

        omnivoreGenes.put(Gen.REACT_TO_A_NEED, 200);
        omnivoreGenes.put(Gen.REACT_TO_P_NEED, 200);
        omnivoreGenes.put(Gen.DO_NOTHING_NEED, 150);
        omnivoreGenes.put(Gen.REPRODUCTION_NEED, 400);

        return omnivoreGenes;
    }

    public static Species FIRST_PLANT = new
            Species(new Genome(plantTemplate()),null);

    public static Species FIRST_ANIMAL = new
            Species(new Genome(animalTemplate()), BehaviorFactory.defaultBehaviors());

    public static Species FIRST_CARNIVORE = new
            Species(new Genome(carnivoreTemplate()),BehaviorFactory.defaultBehaviors(9));

    public static Species FIRST_OMNIVORE = new
            Species(new Genome(omnivoreTemplate()), BehaviorFactory.defaultBehaviors(5));
}


