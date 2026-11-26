# Taller 03 POO - Spooky Season

Programa en Java, hecho con Programación Orientada a Objetos, que simula un minijuego de monstruos para Halloween. El jugador elige monstruos para competir en distintos minijuegos, puede usar habilidades especiales y acumula puntaje. Los datos se cargan y guardan en archivos txt.

**Integrantes:**
- Vicente Augusto Matte Barraza - 21.753.089-K - ITI

## Descripcion

El programa lee dos archivos de entrada:
1. `Monstruos.txt`: un monstruo por línea, con formato `Tipo;atributos...`
2. `Registros.txt`: un jugador por línea, con formato `Nombre;PuntajeMaximo`

## Menu

- Jugar un minijuego
- Ver catálogo de monstruos
- Ver historial de la sesión
- Ver ranking de jugadores
- Terminar sesión
- Salir

## Minijuegos disponibles

- **Carrera del Cementerio** — premia habilidad Volador
- **Caza de Calabazas** — premia habilidad Mordedor
- **Lanzamiento de Lápidas** — premia habilidad Furioso
- **Sobrevivir al Amanecer** — premia habilidad Regenerable

Usar la habilidad correcta en el minijuego otorga un multiplicador x1.5 al puntaje.

## Estructura del proyecto
## Estructura del proyecto

```
Taller03/
├── src/
│   └── taller03/
│       ├── Main.java
│       ├── Sistema.java
│       ├── Monstruo.java
│       ├── Zombi.java
│       ├── Vampiro.java
│       ├── Momia.java
│       ├── HombreLobo.java
│       ├── Mordedor.java
│       ├── Volador.java
│       ├── Regenerable.java
│       ├── Furioso.java
│       ├── Minijuego.java
│       ├── VisitorMinijuego.java
│       ├── CarreraDelCementerio.java
│       ├── CazaDeCalabazas.java
│       ├── LanzamientoDeLapidas.java
│       ├── SobrevivirAlAmanecer.java
│       ├── Jugador.java
│       └── EntradaHistorial.java
├── Monstruos.txt
└── Registros.txt
```
