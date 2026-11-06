package taller03;

// Subclase HombreLobo. Habilidades: Mordedor, Furioso.
// Atributos propios: ferocidad (1-100), faseLunar (1-4).
public class HombreLobo extends Monstruo implements Mordedor, Furioso {

	private int ferocidad;
	private int faseLunar;

	// Constructor de HombreLobo
	public HombreLobo(int vida, int velocidad, int fuerza, int resistencia, int ferocidad, int faseLunar) {
		super("HombreLobo", vida, velocidad, fuerza, resistencia);
		this.ferocidad = ferocidad;
		this.faseLunar = faseLunar;
	}

	public int getFerocidad() {
		return ferocidad;
	}

	public int getFaseLunar() {
		return faseLunar;
	}

	@Override
	public double aceptar(VisitorMinijuego visitor) {
		return visitor.visitar(this);
	}

	@Override
	public String morder() {
		return "El hombre lobo desgarra con una mordida feroz (ferocidad " + ferocidad + ").";
	}

	@Override
	public String enfurecerse() {
		return "El hombre lobo aulla a la luna (fase " + faseLunar + ") y entra en berserker.";
	}

	@Override
	public String atributosPropios() {
		return "Ferocidad " + ferocidad + " | Luna " + faseLunar;
	}

	@Override
	public String habilidades() {
		return "Morder, Enfurecerse";
	}
}