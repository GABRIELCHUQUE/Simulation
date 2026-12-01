package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

/** Datos del entorno disponibles para puntuar los estímulos externos. */
public interface StimulusContext {
    boolean plantSeen();
    boolean preySeen(Animal observer);

    default boolean mateSeen(Animal observer) {
        return false;
    }

    /** Distancia Chebyshev al depredador vivo más cercano; MAX_VALUE si no existe. */
    default int nearestPredatorDistance(Animal observer) {
        return Integer.MAX_VALUE;
    }

    /** Indica si el campo visual contiene un cadáver aprovechable. */
    default boolean corpseSeen(Animal observer) {
        return false;
    }
}
