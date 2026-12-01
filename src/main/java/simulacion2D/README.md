# Simulación 2D cenital

Ejecuta `simulacion2D.Simulacion2DApp` desde IntelliJ IDEA. La aplicación crea un `World` nuevo, inicializa plantas, herbívoros, omnívoros y carnívoros mediante `InitPopsService` y abre la ventana Swing.

Requisitos: JDK 16 o superior. La interfaz usa Swing y Java2D; no requiere dependencias gráficas externas.

## Organización

- `Simulacion2DApp`: punto de entrada e inicialización del mundo.
- `control/SimulationController`: reloj Swing; cada paso invoca `World.turn()`.
- `view/WorldPanel`: renderiza terreno, humedad, agua, plantas, animales y la última decisión al inspeccionar una casilla.
- `ui/Simulacion2DFrame`: ventana principal.
- `ui/ControlPanel`: controles, zoom, velocidad, población, nacimientos, muertes y cacerías.

## Integración

La interfaz no duplica las reglas de los organismos. Consulta `World`, `WorldMap` y `Tile`; el desplazamiento, alimentación, Utility AI, combate, reproducción y descomposición siguen ejecutándose en el motor.
