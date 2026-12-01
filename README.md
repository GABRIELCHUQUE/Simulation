# Simulation — simulador ecológico 2D

Proyecto Java organizado con Maven. Incluye el motor ecológico y una interfaz Swing 2D con vista cenital que representa el estado real de `World`, sin duplicar las reglas de los organismos.

## Requisitos y ejecución

- JDK 16 o superior.
- IntelliJ IDEA con soporte Maven.
- No necesita JavaFX ni dependencias gráficas externas.

Abre la carpeta que contiene `pom.xml` en IntelliJ. Como punto de entrada, ejecuta:

`simulacion2D.Simulacion2DApp`

La ventana genera un mundo de 40 × 60. Puedes pasar dos argumentos de programa para cambiarlo, por ejemplo `50 70`.

Controles de la interfaz:

- **Iniciar / Pausar**: ejecuta o detiene el reloj de la simulación.
- **Avanzar paso**: ejecuta un turno real de `World.turn()`.
- **Velocidad**: ajusta los turnos por segundo.
- **Zoom + / Zoom −**: cambia el tamaño de los tiles.
- **Clic sobre un tile**: inspecciona terreno, humedad, organismo, salud, energía y última decisión de Utility AI.

## Arquitectura

### Motor del mundo

- `Mundo.Fisico.World`: coordina el reloj, ambiente, turnos, población, nacimientos, muertes y eventos.
- `Mundo.Fisico.WorldMap` / `Tile` / `Terrain`: mapa, casillas, terreno y agua superficial.
- `Mundo.Ambiente`: iluminación día/noche, temperatura/humedad y precipitación.
- `Mundo.Poblacion`: registro espacial, combate y descomposición de cadáveres.

### Organismos y decisión

- `Lifeform`: salud, energía, reserva, biomasa, crecimiento, edad y senescencia.
- `Animal`: metabolismo, digestión, movimiento, dieta, reproducción y ciclo de decisión.
- `Plant`: fotosíntesis, raíces, metabolismo y reproducción vegetativa por fragmentación.
- `Brain` / `Perception` / `Context` / `Status`: percepción, contexto y evaluación de estímulos.
- `UtilityAI`: calcula pesos de utilidad para hambre, sueño, reproducción, plantas, presas, amenazas y exploración.
- `BehaviorFactory`: asocia cada `Stimulus` con un `Behavior` según la dieta.
- `CombatManager`: ataques, mitigación por armadura, contraataque y registro de muertes por caza.

### Interfaz 2D

El paquete `simulacion2D` contiene el punto de entrada, controlador del reloj Swing, panel de renderizado cenital y panel de controles/estadísticas. La vista consulta el modelo; no simula movimiento ni alimentación por su cuenta.

## Sistemas implementados en esta versión

### Etapa 1 — alimentación y desplazamiento

- Herbívoros buscan plantas vivas con biomasa disponible, se desplazan hacia ellas y cosechan una cantidad limitada por la capacidad digestiva.
- Carnívoros persiguen animales no carnívoros, y pueden aprovechar cadáveres.
- Omnívoros comparan distancias de alimento vegetal y presas; prefieren plantas salvo que una presa resulte claramente más cercana.
- El agotamiento de un recurso activa la búsqueda de otro; el estómago tiene capacidad y digestión progresiva.
- Movimiento en ocho direcciones, con restricciones de terreno y ocupación.

### Etapa 2 — combate y mortalidad

- Un atacante puede dar como máximo un golpe por turno.
- El daño depende de la mandíbula, condición corporal y armadura del defensor.
- Una presa muerta puede convertirse en alimento; el combate registra las cacerías exitosas.
- El metabolismo consume energía, reservas y biomasa corporal; la inanición acaba causando daño verdadero y muerte.
- La edad aumenta una vez por día y la senescencia causa daño gradual después del umbral genético.
- Los cadáveres se descomponen y liberan la casilla.

### Etapa 3 — crecimiento y reproducción

- Los animales acumulan progreso de crecimiento hasta alcanzar madurez.
- La reproducción animal requiere dos individuos vivos, maduros, compatibles, con salud y energía suficientes, y una casilla libre cercana.
- El descendiente combina genomas de ambos progenitores, aplica mutación limitada y nace con reservas reducidas.
- Se aplican costo energético y enfriamiento reproductivo.
- Las plantas se reproducen por fragmentación cuando la red de raíces permite separar una rama y el límite de población lo permite.

### Etapa 4 — Utility AI e inspección

- En cada decisión se evalúan los estímulos disponibles y se conserva el peso de cada uno.
- El ganador selecciona el comportamiento desde `Map<Stimulus, Behavior>`.
- Las presas priorizan huir cuando un carnívoro está cerca.
- La inspección de la interfaz muestra el último estímulo ganador y el mapa de pesos del animal seleccionado.
- Las estadísticas separan población por dieta, nacimientos, muertes, cacerías, desplazamientos, agua, tierra, luz y humedad.

### Etapa 5 — límites ecológicos y balance

- El mapa genera pequeñas zonas de agua y mantiene suelo terrestre suficiente para organismos.
- La población vegetal tiene un límite relacionado con las casillas de tierra.
- Herbívoros y omnívoros comparten un límite de consumidores primarios según la capacidad del terreno.
- La cantidad de carnívoros depende de la población de presas; los valores metabólicos y digestivos de los carnívoros están ajustados para evitar su extinción inmediata.
- El balance sigue siendo un modelo simplificado y estocástico; resultados concretos dependen de la semilla aleatoria y del tamaño del mapa.

## Validación

Hay una batería sin dependencias externas en `src/test/java/validacion/SimulationIntegrationChecks.java`. Ejecútala desde IntelliJ con su método `main`. Comprueba:

1. alimentación, digestión y desplazamiento;
2. daño de combate, límite de ataque y selección de huida;
3. muerte por inanición y descomposición;
4. mortalidad por vejez;
5. un ecosistema de 40 × 60 durante 1000 turnos, con plantas, herbívoros, omnívoros, carnívoros, nacimientos, muertes, cacerías y desplazamientos.

También puedes compilar el proyecto desde la terminal:

`mvn clean test`

Para empaquetar:

`mvn package`

La batería de integración es una clase ejecutable manualmente; no depende de JUnit. La simulación usa aleatoriedad centralizada en `Algoritmos.Randomizer`, por lo que las pruebas pueden fijar una semilla.

## Alcance y limitaciones conocidas

- El agua ya forma parte del mapa y de la visualización, pero todavía no existe una necesidad de sed/ingesta de agua integrada en Utility AI.
- No se implementaron enfermedades, gestación, cuidado parental, selección sexual ni evolución de especies a largo plazo.
- La reproducción animal usa herencia biparental simplificada; no representa sexos ni reproducción gestacional.
- Los umbrales ecológicos son parámetros iniciales para una demostración estable, no un modelo científico calibrado.
