package Organismos.Organos.Cerebro.Regiones;

import Organismos.Organos.Cerebro.Comportamiento.Comportamientos.Behavior;
import Organismos.Organos.Cerebro.Comportamiento.StimulusInfo;
import Organismos.Organos.Cerebro.Comportamiento.Stimulus;

import java.util.Map;
import java.util.Set;

public final class Thalamus {
    /// Atributos
    private final Map<Stimulus, StimulusInfo> stimuli;

    /// Constructor
    public Thalamus(Map<Stimulus, StimulusInfo> stimuli) {
        this.stimuli = stimuli;
    }

    /// Métodos
    public Behavior behaviorToPriority(Set<Stimulus> stimuli) {
        Stimulus priority = Stimulus.NONE;
        int weight = Integer.MIN_VALUE;

        for (Stimulus s: stimuli) {
            StimulusInfo current = this.stimuli.get(s);
            if (current == null) continue;

            int auxWeight = this.stimuli.get(s).getWeight();
            if (auxWeight > weight) {
                weight = auxWeight;
                priority = s;
            }
        }

        return this.stimuli.get(priority).getBehavior();
    }

    public void updateStimuli(Hypothalamus hypothalamus) {
        StimulusInfo aux = stimuli.get(Stimulus.HUNGER);
        aux.setWeight(hypothalamus.getHunger());

        aux = stimuli.get(Stimulus.SLEEPINESS);
        aux.setWeight(hypothalamus.getSleep());
    }
}
