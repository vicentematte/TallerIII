package taller03;

// Minijuego 2: Caza de Calabazas.
// Habilidad premiada: Mordedor.
// Formulas del enunciado seccion 3.1.
public class CazaDeCalabazas implements Minijuego, VisitorMinijuego {

	@Override
	public String getNombre() {
		return "Caza de Calabazas";
	}

	@Override
	public String getDescripcion() {
		return "Muerde la mayor cantidad de calabazas del huerto en 60 segundos.";
	}

	@Override
	public String getHabilidadPremiada() {
		return "Mordedor";
	}

	@Override
	public double calcularPotencial(Monstruo monstruo) {
		return monstruo.aceptar(this);
	}

	// ---- Visitor: formulas exactas del enunciado ----

	@Override
	public double visitar(Zombi zombi) {
		// Zombi: FuerzaDeMordida x Vida / 100 + Resistencia / 2
		return zombi.getFuerzaDeMordida() * zombi.getVida() / 100.0 + zombi.getResistencia() / 2.0;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// Vampiro: (Fuerza + Velocidad) / 3
		return (vampiro.getFuerza() + vampiro.getVelocidad()) / 3.0;
	}

	@Override
	public double visitar(Momia momia) {
		// Momia: LongitudVendajes x Fuerza / 200
		return momia.getLongitudVendajes() * momia.getFuerza() / 200.0;
	}

	@Override
	public double visitar(HombreLobo hombreLobo) {
		// HombreLobo: Ferocidad x FaseLunar / 4 + Velocidad / 4
		return hombreLobo.getFerocidad() * hombreLobo.getFaseLunar() / 4.0 + hombreLobo.getVelocidad() / 4.0;
	}
}