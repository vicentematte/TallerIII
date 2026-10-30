package taller03;

// Interfaz Visitor para el patron Visitor (bonificacion).
// Cada minijuego implementa esta interfaz con las 4 formulas, una por tipo de monstruo.
public interface VisitorMinijuego {
    double visitar(Zombi zombi);
    double visitar(Vampiro vampiro);
    double visitar(Momia momia);
    double visitar(HombreLobo hombreLobo);
}