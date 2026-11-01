package taller03;

// Subclase Zombi. Habilidades: Mordedor, Regenerable.
// Atributo propio: fuerzaDeMordida.
public class Zombi extends Monstruo implements Mordedor, Regenerable {

	private int fuerzaDeMordida;

	// Constructor: crea un zombi con todos sus datos
	public Zombi(int vida, int velocidad, int fuerza, int resistencia, int fuerzaDeMordida) {
		super("Zombi", vida, velocidad, fuerza, resistencia);
		this.fuerzaDeMordida = fuerzaDeMordida;
	}

	public int getFuerzaDeMordida() {
		return fuerzaDeMordida;
	}

	public void setFuerzaDeMordida(int fuerzaDeMordida) {
		this.fuerzaDeMordida = fuerzaDeMordida;
	}

	@Override
	public double aceptar(VisitorMinijuego visitor) {
		return visitor.visitar(this);
	}

	@Override
	public String morder() {
		return "El zombi clava sus dientes podridos con toda su fuerza de mordida (" + fuerzaDeMordida + ").";
	}

	@Override
	public String regenerarse() {
		return "El zombi regenera sus tejidos descompuestos lentamente.";
	}

	@Override
	public String atributosPropios() {
		return "Mordida " + fuerzaDeMordida;
	}

	@Override
	public String habilidades() {
		return "Morder, Regenerarse";
	}
}