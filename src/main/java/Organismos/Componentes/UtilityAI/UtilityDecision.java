package Organismos.Componentes.UtilityAI;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public record UtilityDecision(
        Stimulus selectedStimulus,
        int selectedWeight,
        Map<Stimulus, Integer> weights
) {
    public UtilityDecision {
        Objects.requireNonNull(selectedStimulus, "selectedStimulus no puede ser null");
        EnumMap<Stimulus, Integer> snapshot = new EnumMap<>(Stimulus.class);
        if (weights != null) snapshot.putAll(weights);
        weights = Collections.unmodifiableMap(snapshot);
    }
}

