package taller03;

// Minijuego 4: Sobrevivir al Amanecer.
// Habilidad premiada: Regenerable.
// Formulas del enunciado seccion 3.1.
public class SobrevivirAlAmanecer implements Minijuego, VisitorMinijuego {

	@Override
	public String getNombre() {
		return "Sobrevivir al Amanecer";
	}

	@Override
	public String getDescripcion() {
		return "Aguanta en pie cuando salgan los primeros rayos de sol.";
	}

	@Override
	public String getHabilidadPremiada() {
		return "Regenerable";
	}

	@Override
	public double calcularPotencial(Monstruo monstruo) {
		return monstruo.aceptar(this);
	}

	// ---- Visitor: formulas exactas del enunciado ----

	@Override
	public double visitar(Zombi zombi) {
		// Zombi: Resistencia x Vida / 100
		return (double) zombi.getResistencia() * zombi.getVida() / 100.0;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// Vampiro: Resistencia x ResistenciaAlSol / 100
		return (double) vampiro.getResistencia() * vampiro.getResistenciaAlSol() / 100.0;
	}

	@Override
	public double visitar(Momia momia) {
		// Momia: (Resistencia + Vida) / 2 x (1 + LongitudVendajes / 300)
		return (momia.getResistencia() + momia.getVida()) / 2.0 * (1.0 + momia.getLongitudVendajes() / 300.0);
	}

	@Override
	public double visitar(HombreLobo hombreLobo) {
		// HombreLobo: (Resistencia + Vida) / 2 x (5 - FaseLunar) / 4
		return (hombreLobo.getResistencia() + hombreLobo.getVida()) / 2.0 * (5.0 - hombreLobo.getFaseLunar()) / 4.0;
	}
}