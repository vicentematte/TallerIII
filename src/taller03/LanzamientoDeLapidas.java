package taller03;

// Minijuego 3: Lanzamiento de Lapidas.
// Habilidad premiada: Furioso.
// Formulas del enunciado seccion 3.1.
public class LanzamientoDeLapidas implements Minijuego, VisitorMinijuego {

	@Override
	public String getNombre() {
		return "Lanzamiento de Lapidas";
	}

	@Override
	public String getDescripcion() {
		return "Lanza una lapida lo mas lejos posible.";
	}

	@Override
	public String getHabilidadPremiada() {
		return "Furioso";
	}

	@Override
	public double calcularPotencial(Monstruo monstruo) {
		return monstruo.aceptar(this);
	}

	// ---- Visitor: formulas exactas del enunciado ----

	@Override
	public double visitar(Zombi zombi) {
		// Zombi: Fuerza x Resistencia / 100
		return (double) zombi.getFuerza() * zombi.getResistencia() / 100.0;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// Vampiro: Fuerza + VelocidadDeVuelo / 4
		return vampiro.getFuerza() + vampiro.getVelocidadDeVuelo() / 4.0;
	}

	@Override
	public double visitar(Momia momia) {
		// Momia: Fuerza + LongitudVendajes / 10
		return momia.getFuerza() + momia.getLongitudVendajes() / 10.0;
	}

	@Override
	public double visitar(HombreLobo hombreLobo) {
		// HombreLobo: Fuerza + Ferocidad x FaseLunar / 8
		return hombreLobo.getFuerza() + hombreLobo.getFerocidad() * hombreLobo.getFaseLunar() / 8.0;
	}
}