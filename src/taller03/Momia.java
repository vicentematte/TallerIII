package taller03;

// Subclase Momia. Habilidades: Regenerable, Furioso.
// Atributo propio: longitudVendajes.
public class Momia extends Monstruo implements Regenerable, Furioso {

    private int longitudVendajes;

    // Constructor
    public Momia(int vida, int velocidad, int fuerza, int resistencia, int longitudVendajes) {
        super("Momia", vida, velocidad, fuerza, resistencia);
        this.longitudVendajes = longitudVendajes;
    }

    public int getLongitudVendajes() { return longitudVendajes; }

    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String regenerarse() {
        return "La momia envuelve sus heridas con sus vendajes de " + longitudVendajes + " metros.";
    }

    @Override
    public String enfurecerse() {
        return "La momia lanza sus vendajes con furia ancestral, enlazando todo a su paso.";
    }

    @Override
    public String atributosPropios() {
        return "Vendajes " + longitudVendajes + "m";
    }

    @Override
    public String habilidades() {
        return "Regenerarse, Enfurecerse";
    }
}