package Mundo.Poblacion;


import Algoritmos.Randomizer;
import Mundo.Fisico.Tile;
import Organismos.Lifeform;
import Organismos.Plant;

import java.util.*;

/**
 * Mantiene los índices de población. PopulationManager coordina
 * el registro espacial y delega aquí la consistencia de los índices.
 */
public final class PopulationRegister {
    /// Atributos
    private final Map<Lifeform, Tile> locations = new HashMap<>();
    private final Map<Integer, Lifeform> lifeforms = new HashMap<>();

    /// Métodos de gestión
    public Lifeform lifeformById(int id) {
        return lifeforms.get(id);
    }

    public void register(Lifeform lifeform, Tile tile) {
        if (lifeform == null || tile == null) throw new IllegalArgumentException("El organismo y la casilla son obligatorios");
        if (locations.containsKey(lifeform)) throw new IllegalStateException("El organismo ya está registrado");

        int id = generateId(); lifeform.setId(id);
        lifeforms.put(id,lifeform);
        locations.put(lifeform,tile);
    }

    public Tile unregister(Lifeform lifeform) {
        if (lifeform == null) return null;
        Tile tile = locations.remove(lifeform);
        lifeforms.remove(lifeform.getId());
        return tile;
    }

    private int generateId() {
        while (true) {
            int n = Randomizer.RANDOM.nextInt(Integer.MAX_VALUE);
            if (!lifeforms.containsKey(n)) return n;
        }
    }

    /// Métodos de locación
    public Tile locationOf(Lifeform lifeform) {
        return locations.get(lifeform);
    }

    public void move(Lifeform lifeform, Tile destination) {
        if (!locations.containsKey(lifeform)) throw new IllegalStateException("Organismo no registrado");
        if (lifeform instanceof Plant) throw new IllegalStateException("Las plantas no pueden moverse");
        locations.put(lifeform, destination);
    }

    /// Métodos básicos
    public int size() {
        return locations.size();
    }

    public boolean contains(Lifeform lifeform) {
        return locations.containsKey(lifeform);
    }

    public Set<Lifeform> snapshot() {
        return new HashSet<>(locations.keySet());
    }
}
