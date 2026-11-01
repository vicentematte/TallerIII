package taller03;

// Subclase Vampiro. Habilidades: Mordedor, Volador.
// Atributos propios: velocidadDeVuelo, resistenciaAlSol.
public class Vampiro extends Monstruo implements Mordedor, Volador {

    private int velocidadDeVuelo;
    private int resistenciaAlSol;

    // Constructor
    public Vampiro(int vida, int velocidad, int fuerza, int resistencia,
                   int velocidadDeVuelo, int resistenciaAlSol) {
        super("Vampiro", vida, velocidad, fuerza, resistencia);
        this.velocidadDeVuelo = velocidadDeVuelo;
        this.resistenciaAlSol = resistenciaAlSol;
    }

    public int getVelocidadDeVuelo() { return velocidadDeVuelo; }
    public int getResistenciaAlSol() { return resistenciaAlSol; }

    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String morder() {
        return "El vampiro hinca sus colmillos afilados con precision mortal.";
    }

    @Override
    public String volar() {
        return "El vampiro despliega sus alas y sale disparado a " + velocidadDeVuelo + " km/h.";
    }

    @Override
    public String atributosPropios() {
        return "Vuelo " + velocidadDeVuelo + " | Sol " + resistenciaAlSol;
    }

    @Override
    public String habilidades() {
        return "Morder, Volar";
    }
}