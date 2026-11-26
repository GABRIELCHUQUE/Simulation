package Organismos.Organos.Cerebro.Comportamiento;

import Organismos.Organos.Cerebro.Comportamiento.Comportamientos.*;

import java.util.HashMap;
import java.util.Map;

public final class Stimuli {
    public static Map<Stimulus,StimulusInfo> animalStimuli() {
        Map<Stimulus,StimulusInfo> stimuli = new HashMap<>();

        stimuli.put(Stimulus.NONE,null);
        stimuli.put(Stimulus.HUNGER,new StimulusInfo(GRAZING,0));
        stimuli.put(Stimulus.SLEEPINESS, new StimulusInfo(REST,0));
        stimuli.put(Stimulus.PLANT_NEARBY,null);
        stimuli.put(Stimulus.ANIMAL_NEARBY,null);
        stimuli.put(Stimulus.REPRODUCTION,new StimulusInfo(MITOSIS,800));

        return stimuli;
    }

    /// COMPORTAMIENTO ESTATICOS
    public static Explore EXPLORE = new Explore();
    public static Rest REST = new Rest();
    public static Grazing GRAZING = new Grazing();
    public static Hunt HUNT = new Hunt();
    public static Mitosis MITOSIS = new Mitosis();
}
