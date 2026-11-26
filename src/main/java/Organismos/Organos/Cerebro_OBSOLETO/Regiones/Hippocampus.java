package Organismos.Organos.Cerebro_OBSOLETO.Regiones;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Hippocampus {
    /// Atributos
    private static final int MAX_ENTRIES = 96;

    private final LinkedHashMap<String,Integer> experiences;

    /// Constructor
    public Hippocampus() {
        this.experiences = new LinkedHashMap<>();
    }

    /// Métodos
    public void remember(String key, int value) {
        if (key == null) return;
        experiences.put(key, value);
        while (experiences.size() > MAX_ENTRIES) {
            experiences.remove(experiences.keySet()
                    .iterator().next());}
    }

    public void rememberLocation(String kind, int row, int col) {
        if (kind == null || kind.isBlank()) return;
        remember(kind + ".row", row);
        remember(kind + ".col", col);
    }

    public int recall(String key, int fallback) {
        Integer value = experiences.get(key);
        return value == null ? fallback : value;
    }

    public int[] recallLocation(String kind) {
        if (kind == null || kind.isBlank()) return null;
        Integer row = experiences.get(kind + ".row");
        Integer col = experiences.get(kind + ".col");
        return row == null || col == null ? null : new int[]{row, col};
    }

    public Map<String,Integer> snapshot(){
        return Collections.unmodifiableMap(new LinkedHashMap<String,Integer>(experiences));
    }
}
