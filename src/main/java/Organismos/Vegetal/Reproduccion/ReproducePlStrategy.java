package Organismos.Vegetal.Reproduccion;

import Organismos.Plant;

/** Estrategia de reproducción vegetal. Devuelve true cuando nació una planta. */
public interface ReproducePlStrategy {
    boolean reproduction(Plant plant);
}
