package Mundo.Ambiente;

import Mundo.Configuracion.Parameters;

/**
 * Gestiona el reloj diario.
 * La simulación puede evolucionar este componente sin que World calcule
 * directamente las reglas del ciclo de luz.
 */
public final class CycleDayNight {
    /// Atributos
    private int currentHour = 12;
    private int lightLv = Parameters.FULL_LIGHT;

    /// Métodos de control del ciclo
    public double updateLightLevel() {
        if (currentHour < 6 || currentHour >= 18) {
            lightLv = 0;
        } else if (currentHour < 9) {
            lightLv = (currentHour - 5) * 30;
        } else if (currentHour < 11) {
            lightLv = Parameters.NORMAL_LIGHT;
        } else if (currentHour < 13) {
            lightLv = Parameters.FULL_LIGHT;
        } else if (currentHour < 15) {
            lightLv = Parameters.NORMAL_LIGHT;
        } else {
            lightLv = (18 - currentHour) * 40;
        }

        return lightLv / (double) Parameters.FULL_LIGHT;
    }

    public boolean isEndOfDay() {
        return currentHour >= Parameters.HOURS_PER_DAY - 1;
    }

    public void advanceHour() {
        currentHour = (currentHour + 1) % Parameters.HOURS_PER_DAY;
    }

    /// Getters
    public int getLightLv() {
        return lightLv;
    }

    public boolean hasLight() {
        return lightLv > 0;
    }
}
