package taller03;

// Interfaz base para todos los minijuegos.
// El calculo de potencial se delega a cada minijuego via Visitor.
public interface Minijuego {

    // Nombre del minijuego
    String getNombre();

    // Descripcion breve del minijuego
    String getDescripcion();

    // Nombre de la habilidad que premia (con multiplicador 1.5)
    String getHabilidadPremiada();

    // Calcula el potencial del monstruo en este minijuego.
    // Usa el patron Visitor: delega en aceptar() del monstruo.
    double calcularPotencial(Monstruo monstruo);
}