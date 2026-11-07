package taller03;

// Minijuego 1: Carrera del Cementerio.
// Habilidad premiada: Volador.
// Formulas del enunciado seccion 3.1.
public class CarreraDelCementerio implements Minijuego, VisitorMinijuego {

	@Override
	public String getNombre() {
		return "Carrera del Cementerio";
	}

	@Override
	public String getDescripcion() {
		return "Recorre el cementerio de punta a punta antes de que el sepulturero te vea.";
	}

	@Override
	public String getHabilidadPremiada() {
		return "Volador";
	}

	@Override
	public double calcularPotencial(Monstruo monstruo) {
		return monstruo.aceptar(this);
	}

	// ---- Visitor: formulas exactas del enunciado ----

	@Override
	public double visitar(Zombi zombi) {
		// Zombi: Velocidad x Resistencia / 100
		return (double) zombi.getVelocidad() * zombi.getResistencia() / 100.0;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// Vampiro: (Velocidad + 2 x VelocidadDeVuelo) / 2
		return (vampiro.getVelocidad() + 2.0 * vampiro.getVelocidadDeVuelo()) / 2.0;
	}

	@Override
	public double visitar(Momia momia) {
		// Momia: Velocidad x 100 / (100 + LongitudVendajes)
		return momia.getVelocidad() * 100.0 / (100.0 + momia.getLongitudVendajes());
	}

	@Override
	public double visitar(HombreLobo hombreLobo) {
		// HombreLobo: (Velocidad + Ferocidad/5) x FaseLunar / 4
		return (hombreLobo.getVelocidad() + hombreLobo.getFerocidad() / 5.0) * hombreLobo.getFaseLunar() / 4.0;
	}
}