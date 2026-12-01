package Organismos.Componentes;

import Organismos.Componentes.Genetica.Gen;

import java.util.HashMap;
import java.util.Map;

public final class Templates {
    public static Map<Gen,Integer> lucaTemplate() {
        Map<Gen,Integer> LUCA = new HashMap<>();
        LUCA.put(Gen.MAX_BIOMASS, 20);
        LUCA.put(Gen.MIN_BIOMASS, 200);
        LUCA.put(Gen.MAX_ENERGY, 20);
        LUCA.put(Gen.MAX_HEALTH, 50);

        LUCA.put(Gen.BIOMASS_DENSITY, 2);
        LUCA.put(Gen.QUOTA_ENERGY, 10);
        LUCA.put(Gen.CURATION_FACTOR, 1);

        LUCA.put(Gen.ARMOR,100);

        LUCA.put(Gen.REPRODUCTION_COOLDOWN,50);
        LUCA.put(Gen.BIRTH_BIOMASS_RATIO, 100);
        LUCA.put(Gen.MATURITY, 30);
        LUCA.put(Gen.GROW_FACTOR, 1);
        LUCA.put(Gen.OLD_AGE_START, 80);
        return LUCA;
    }

    public static Map<Gen,Integer> plantTemplate() {
        Map<Gen,Integer> plantGenes = lucaTemplate();
        plantGenes.put(Gen.QUOTA_WATER,1);
        plantGenes.put(Gen.PHOTO_EFFICIENCY,4);
        plantGenes.put(Gen.LIGHT_RESISTANCE,90);
        plantGenes.put(Gen.RESISTANCE_WATER,75);
        return plantGenes;
    }

    public static Map<Gen,Integer> animalTemplate() {
        Map<Gen,Integer> animalGenes = lucaTemplate();
        animalGenes.put(Gen.MAX_ENERGY, 50);
        animalGenes.put(Gen.MAX_BIOMASS, 30);
        animalGenes.put(Gen.MAX_AWAKE_TIME, 10);
        animalGenes.put(Gen.DIGESTION_COST, 2);
        animalGenes.put(Gen.DIGESTION_RATE, 20);
        animalGenes.put(Gen.STOMACH_BIOMASS, 20);

        animalGenes.put(Gen.DIET, 500);
        animalGenes.put(Gen.JAW_STRENGTH, 15);
        animalGenes.put(Gen.VISION_RADIUS, 4);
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
        carnivoreGenes.put(Gen.JAW_STRENGTH, 60);
        carnivoreGenes.put(Gen.DIGESTION_COST, 3);
        carnivoreGenes.put(Gen.DIGESTION_RATE, 25);
        carnivoreGenes.put(Gen.STOMACH_BIOMASS, 25);

        carnivoreGenes.put(Gen.VISION_RADIUS, 6);
        carnivoreGenes.put(Gen.MOVEMENT_POINTS, 2);

        carnivoreGenes.put(Gen.REACT_TO_A_NEED, 300);
        carnivoreGenes.put(Gen.REACT_TO_P_NEED, 100);
        carnivoreGenes.put(Gen.DO_NOTHING_NEED, 100);
        carnivoreGenes.put(Gen.REPRODUCTION_NEED, 400);

        return carnivoreGenes;
    }
}


