package taller03;

// Representa a un jugador con su nombre y record de puntaje maximo.
public class Jugador {

	private String nombre;
	private int puntajeMaximo;

	// Constructor: recibe nombre y puntaje maximo (0 si es nuevo)
	public Jugador(String nombre, int puntajeMaximo) {
		this.nombre        = nombre;
		this.puntajeMaximo = puntajeMaximo;
	}

	public String getNombre() {
		return nombre;
	}

	public int getPuntajeMaximo() {
		return puntajeMaximo;
	}

	public void setPuntajeMaximo(int puntajeMaximo) {
		this.puntajeMaximo = puntajeMaximo;
	}
}