package taller03;

// Registra una entrada del historial de sesion:
// en que minijuego participo, con que monstruo, que habilidad uso y el puntaje.
public class EntradaHistorial {

	private String minijuego;
	private String monstruo;
	private String habilidad;
	private int puntaje;

	// Constructor
	public EntradaHistorial(String minijuego, String monstruo, String habilidad, int puntaje) {
		this.minijuego = minijuego;
		this.monstruo  = monstruo;
		this.habilidad = habilidad;
		this.puntaje   = puntaje;
	}

	public String getMinijuego() { return minijuego; }
	public String getMonstruo()  { return monstruo; }
	public String getHabilidad() { return habilidad; }
	public int getPuntaje()      { return puntaje; }

	@Override
	public String toString() {
		return minijuego + " | " + monstruo + " | Habilidad: " + habilidad + " | " + puntaje + " pts";
	}
}