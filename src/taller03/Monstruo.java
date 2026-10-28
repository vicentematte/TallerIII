package taller03;

// Clase abstracta base para todos los monstruos.
// Contiene los atributos comunes y el metodo abstracto aceptar (Visitor).
public abstract class Monstruo {

	private String tipo;
	private int vida;
	private int velocidad;
	private int fuerza;
	private int resistencia;

	// Constructor base
	public Monstruo(String tipo, int vida, int velocidad, int fuerza, int resistencia) {
		this.tipo        = tipo;
		this.vida        = vida;
		this.velocidad   = velocidad;
		this.fuerza      = fuerza;
		this.resistencia = resistencia;
	}

	public String getTipo() {
		return tipo;
	}

	public int getVida() {
		return vida;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public int getFuerza() {
		return fuerza;
	}

	public int getResistencia() {
		return resistencia;
	}

	// Patron Visitor: cada subclase llama visitor.visitar(this) con su propio tipo
	public abstract double aceptar(VisitorMinijuego visitor);

	// Retorna los atributos propios del monstruo (sin los base)
	public abstract String atributosPropios();

	// Retorna las habilidades del monstruo
	public abstract String habilidades();

	// Muestra atributos base comunes
	public String atributosBase() {
		return "Vida " + vida + " | Vel " + velocidad + " | Fue " + fuerza + " | Res " + resistencia;
	}
}