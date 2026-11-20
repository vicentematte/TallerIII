package taller03;

import java.io.*;
import java.util.*;

// Sistema: contiene toda la logica y los datos del programa.
// No usa Scanner, no imprime nada, no lee archivos directamente de texto.
// Se comunica con Main mediante valores de retorno.
public class Sistema {

	private ArrayList<Monstruo>          monstruos;
	private ArrayList<Jugador>           jugadores;
	private ArrayList<Minijuego>         minijuegos;
	private LinkedList<EntradaHistorial> historial;

	// Estado de sesion actual
	private Jugador jugadorActual;
	private ArrayList<Monstruo> monstruosDisponibles;
	private boolean[] minijuegosJugados;
	private int puntajeSesion;

	// Constructor: inicializa colecciones y carga los 4 minijuegos
	public Sistema() {
		monstruos            = new ArrayList<>();
		jugadores            = new ArrayList<>();
		historial            = new LinkedList<>();
		monstruosDisponibles = new ArrayList<>();
		minijuegos           = new ArrayList<>();

		minijuegos.add(new CarreraDelCementerio());
		minijuegos.add(new CazaDeCalabazas());
		minijuegos.add(new LanzamientoDeLapidas());
		minijuegos.add(new SobrevivirAlAmanecer());

		minijuegosJugados = new boolean[4];
	}

	// ============================================================
	//  CARGA DE ARCHIVOS
	// ============================================================

	// Lee Monstruos.txt y carga los monstruos validos en la lista
	public int cargarMonstruos(String rutaArchivo) {
		int cargados = 0;

		try {
			Scanner sc = new Scanner(new File(rutaArchivo));
			int numLinea = 0;

			while (sc.hasNextLine()) {
				numLinea++;
				String linea = sc.nextLine().trim();
				if (linea.isEmpty()) continue;

				String[] partes = linea.split(";");

				try {
					Monstruo m = parsearMonstruo(partes, numLinea);
					if (m != null) {
						monstruos.add(m);
						cargados++;
					}
				} catch (Exception e) {
					System.out.println("[AVISO] Linea " + numLinea + " descartada: " + e.getMessage());
				}
			}
			sc.close();

		} catch (FileNotFoundException e) {
			System.out.println("[ERROR] Archivo no encontrado: " + rutaArchivo);
		}

		return cargados;
	}

	// Parsea una linea de Monstruos.txt y retorna el objeto, lanza Exception si es invalida
	private Monstruo parsearMonstruo(String[] p, int numLinea) throws Exception {
		if (p.length < 1) throw new Exception("linea vacia");

		String tipo = p[0].trim();

		switch (tipo) {
		case "Zombi": {
			if (p.length != 6) throw new Exception("Zombi requiere 6 campos, tiene " + p.length);
			int vida        = validarRango(parseInt(p[1], "vida"),            1, 200, "vida");
			int velocidad   = validarRango(parseInt(p[2], "velocidad"),       1, 100, "velocidad");
			int fuerza      = validarRango(parseInt(p[3], "fuerza"),          1, 100, "fuerza");
			int resistencia = validarRango(parseInt(p[4], "resistencia"),     1, 100, "resistencia");
			int mordida     = validarRango(parseInt(p[5], "fuerzaDeMordida"), 1, 100, "fuerzaDeMordida");
			return new Zombi(vida, velocidad, fuerza, resistencia, mordida);
		}
		case "Vampiro": {
			if (p.length != 7) throw new Exception("Vampiro requiere 7 campos, tiene " + p.length);
			int vida        = validarRango(parseInt(p[1], "vida"),             1, 200, "vida");
			int velocidad   = validarRango(parseInt(p[2], "velocidad"),        1, 100, "velocidad");
			int fuerza      = validarRango(parseInt(p[3], "fuerza"),           1, 100, "fuerza");
			int resistencia = validarRango(parseInt(p[4], "resistencia"),      1, 100, "resistencia");
			int vuelo       = validarRango(parseInt(p[5], "velocidadDeVuelo"), 1, 100, "velocidadDeVuelo");
			int sol         = validarRango(parseInt(p[6], "resistenciaAlSol"), 1, 100, "resistenciaAlSol");
			return new Vampiro(vida, velocidad, fuerza, resistencia, vuelo, sol);
		}
		case "Momia": {
			if (p.length != 6) throw new Exception("Momia requiere 6 campos, tiene " + p.length);
			int vida        = validarRango(parseInt(p[1], "vida"),             1, 200, "vida");
			int velocidad   = validarRango(parseInt(p[2], "velocidad"),        1, 100, "velocidad");
			int fuerza      = validarRango(parseInt(p[3], "fuerza"),           1, 100, "fuerza");
			int resistencia = validarRango(parseInt(p[4], "resistencia"),      1, 100, "resistencia");
			int vendajes    = validarRango(parseInt(p[5], "longitudVendajes"), 1, 300, "longitudVendajes");
			return new Momia(vida, velocidad, fuerza, resistencia, vendajes);
		}
		case "HombreLobo": {
			if (p.length != 7) throw new Exception("HombreLobo requiere 7 campos, tiene " + p.length);
			int vida        = validarRango(parseInt(p[1], "vida"),        1, 200, "vida");
			int velocidad   = validarRango(parseInt(p[2], "velocidad"),   1, 100, "velocidad");
			int fuerza      = validarRango(parseInt(p[3], "fuerza"),      1, 100, "fuerza");
			int resistencia = validarRango(parseInt(p[4], "resistencia"), 1, 100, "resistencia");
			int ferocidad   = validarRango(parseInt(p[5], "ferocidad"),   1, 100, "ferocidad");
			int faseLunar   = validarRango(parseInt(p[6], "faseLunar"),   1,   4, "faseLunar");
			return new HombreLobo(vida, velocidad, fuerza, resistencia, ferocidad, faseLunar);
		}
		default:
			throw new Exception("Tipo desconocido: " + tipo);
		}
	}

	// Lee Registros.txt y carga los jugadores validos en la lista
	// Formato: Jugador;PuntajeMaximo
	public int cargarJugadores(String rutaArchivo) {
		int cargados = 0;

		try {
			Scanner sc = new Scanner(new File(rutaArchivo));
			int numLinea = 0;

			while (sc.hasNextLine()) {
				numLinea++;
				String linea = sc.nextLine().trim();
				if (linea.isEmpty()) continue;

				String[] partes = linea.split(";");

				if (partes.length != 2) {
					System.out.println("[AVISO] Linea " + numLinea + " de Registros descartada: se esperaban 2 campos, tiene " + partes.length);
					continue;
				}

				String nombreJugador = partes[0].trim();
				if (nombreJugador.isEmpty()) {
					System.out.println("[AVISO] Linea " + numLinea + " de Registros descartada: nombre vacio");
					continue;
				}

				int puntajeMax;
				try {
					puntajeMax = Integer.parseInt(partes[1].trim());
				} catch (NumberFormatException e) {
					System.out.println("[AVISO] Linea " + numLinea + " de Registros descartada: puntaje no numerico");
					continue;
				}

				jugadores.add(new Jugador(nombreJugador, puntajeMax));
				cargados++;
			}
			sc.close();

		} catch (FileNotFoundException e) {
			// Registros.txt no existe: se parte con lista vacia, se crea al guardar
		}

		return cargados;
	}

	// ============================================================
	//  SESION
	// ============================================================

	// Inicia sesion para un jugador (nuevo o existente). Retorna mensaje de bienvenida.
	public String iniciarSesion(String nombre) {
		historial.clear();
		puntajeSesion = 0;
		minijuegosJugados = new boolean[4];
		monstruosDisponibles = new ArrayList<>(monstruos);

		// Buscar si ya existe
		for (Jugador j : jugadores) {
			if (j.getNombre().equalsIgnoreCase(nombre)) {
				jugadorActual = j;
				return "¡Bienvenido de vuelta, " + nombre + "! Tu record actual es de " + j.getPuntajeMaximo() + " puntos.";
			}
		}

		// Jugador nuevo
		jugadorActual = new Jugador(nombre, 0);
		jugadores.add(jugadorActual);
		return "¡Bienvenido, " + nombre + "! Es tu primera vez jugando.";
	}

	public Jugador getJugadorActual() {
		return jugadorActual;
	}

	public int getPuntajeSesion() {
		return puntajeSesion;
	}

	// ============================================================
	//  MINIJUEGOS
	// ============================================================

	// Retorna lista de minijuegos con estado [PENDIENTE] o [JUGADO - X pts]
	public String listarMinijuegosConEstado() {
		StringBuilder sb = new StringBuilder();
		sb.append("------ MINIJUEGOS ------\n");
		for (int i = 0; i < minijuegos.size(); i++) {
			sb.append((i + 1) + ") " + minijuegos.get(i).getNombre());
			if (minijuegosJugados[i]) {
				sb.append("   [JUGADO - " + historial.get(indicePorMinijuego(i)).getPuntaje() + " pts]");
			} else {
				sb.append("   [PENDIENTE]");
			}
			sb.append("\n");
		}
		sb.append("0) Volver");
		return sb.toString();
	}

	// Busca el indice de entrada en historial que corresponde al minijuego i
	private int indicePorMinijuego(int i) {
		String nombre = minijuegos.get(i).getNombre();
		int idx = 0;
		for (EntradaHistorial e : historial) {
			if (e.getMinijuego().equals(nombre)) return idx;
			idx++;
		}
		return 0;
	}

	// Retorna true si el minijuego ya fue jugado en esta sesion
	public boolean minijuegoYaJugado(int idx) {
		return minijuegosJugados[idx];
	}

	// Retorna lista de monstruos disponibles (no usados en esta sesion)
	public String listarMonstruosDisponibles() {
		if (monstruosDisponibles.isEmpty()) return null;

		StringBuilder sb = new StringBuilder();
		sb.append("Elige el monstruo en el que te transformaras:\n");
		for (int i = 0; i < monstruosDisponibles.size(); i++) {
			Monstruo m = monstruosDisponibles.get(i);
			sb.append((i + 1) + ") " + m.getTipo() + "   | " + m.atributosBase() + " | " + m.atributosPropios() + "\n");
		}
		sb.append("0) Volver");
		return sb.toString();
	}

	// Retorna el monstruo disponible en posicion idx (0-based)
	public Monstruo getMonstruoDisponible(int idx) {
		if (idx < 0 || idx >= monstruosDisponibles.size()) return null;
		return monstruosDisponibles.get(idx);
	}

	// Retorna potencial del monstruo para el minijuego
	public double calcularPotencial(int idxMinijuego, Monstruo monstruo) {
		return minijuegos.get(idxMinijuego).calcularPotencial(monstruo);
	}

	// Ejecuta el minijuego: registra resultado, actualiza historial y puntaje
	// habilidadUsada: nombre de la habilidad ("Morder", "Volar", etc.) o "Ninguna"
	// efectiva: true si la habilidad coincide con la premiada del minijuego
	public int ejecutarMinijuego(int idxMinijuego, Monstruo monstruo, String habilidadUsada, boolean efectiva) {
		double potencial = minijuegos.get(idxMinijuego).calcularPotencial(monstruo);
		double multiplicador = efectiva ? 1.5 : 1.0;
		int puntaje = (int) Math.round(potencial * 10 * multiplicador);

		minijuegosJugados[idxMinijuego] = true;
		monstruosDisponibles.remove(monstruo);
		puntajeSesion += puntaje;

		historial.add(new EntradaHistorial(
			minijuegos.get(idxMinijuego).getNombre(),
			monstruo.getTipo(),
			habilidadUsada,
			puntaje
		));

		return puntaje;
	}

	// Retorna la habilidad premiada del minijuego
	public String getHabilidadPremiada(int idxMinijuego) {
		return minijuegos.get(idxMinijuego).getHabilidadPremiada();
	}

	// ============================================================
	//  VISTAS
	// ============================================================

	// Catalogo completo de monstruos con estado (disponible o usado)
	public String mostrarCatalogo() {
		if (monstruos.isEmpty()) return "No hay monstruos cargados.";

		StringBuilder sb = new StringBuilder();
		sb.append("------ CATALOGO DE MONSTRUOS ------\n");

		for (int i = 0; i < monstruos.size(); i++) {
			Monstruo m = monstruos.get(i);
			boolean usado = !monstruosDisponibles.contains(m);
			sb.append((i + 1) + ") [" + m.getTipo() + "] " + m.atributosBase()
					+ " | " + m.atributosPropios()
					+ " | Habilidades: " + m.habilidades());
			if (usado) sb.append(" [USADO]");
			sb.append("\n");
		}

		return sb.toString();
	}

	// Historial de la sesion actual
	public String mostrarHistorial() {
		if (historial.isEmpty()) return "Aun no has jugado ningun minijuego en esta sesion.";

		StringBuilder sb = new StringBuilder();
		sb.append("------ HISTORIAL DE LA SESION ------\n");
		int i = 1;
		for (EntradaHistorial e : historial) {
			sb.append(i + ". " + e.toString() + "\n");
			i++;
		}
		sb.append("Puntaje acumulado: " + puntajeSesion + " pts");
		return sb.toString();
	}

	// Ranking ordenado por puntaje maximo (bubble sort, sin Collections.sort)
	public String mostrarRanking() {
		if (jugadores.isEmpty()) return "No hay jugadores registrados.";

		ArrayList<Jugador> ranking = new ArrayList<>(jugadores);

		// Bubble sort descendente por puntajeMaximo; empate: orden alfabetico
		for (int i = 0; i < ranking.size() - 1; i++) {
			for (int j = 0; j < ranking.size() - 1 - i; j++) {
				Jugador a = ranking.get(j);
				Jugador b = ranking.get(j + 1);
				boolean intercambiar = false;
				if (a.getPuntajeMaximo() < b.getPuntajeMaximo()) {
					intercambiar = true;
				} else if (a.getPuntajeMaximo() == b.getPuntajeMaximo()) {
					if (a.getNombre().compareToIgnoreCase(b.getNombre()) > 0) {
						intercambiar = true;
					}
				}
				if (intercambiar) {
					ranking.set(j, b);
					ranking.set(j + 1, a);
				}
			}
		}

		StringBuilder sb = new StringBuilder();
		sb.append("------ RANKING ------\n");
		for (int i = 0; i < ranking.size(); i++) {
			Jugador j = ranking.get(i);
			sb.append((i + 1) + ". " + j.getNombre() + "   " + j.getPuntajeMaximo() + "\n");
		}
		return sb.toString();
	}

	// ============================================================
	//  TERMINAR SESION Y PERSISTENCIA
	// ============================================================

	// Termina la sesion: actualiza record si corresponde. Retorna mensaje.
	public String terminarSesion() {
		if (historial.isEmpty()) {
			jugadorActual = null;
			return "No jugaste ningun minijuego, no se guardo registro.";
		}

		String msg = "Sesion terminada. Puntaje total: " + puntajeSesion + " puntos.\n";

		if (puntajeSesion > jugadorActual.getPuntajeMaximo()) {
			jugadorActual.setPuntajeMaximo(puntajeSesion);
			msg += "¡Nuevo record! Puntaje guardado: " + puntajeSesion + " puntos.";
		} else {
			msg += "No superaste tu record (" + jugadorActual.getPuntajeMaximo() + "). ¡Suerte para la proxima!";
		}

		jugadorActual = null;
		return msg;
	}

	// Escribe Registros.txt con todos los jugadores actualizados
	public boolean guardarRegistros(String rutaArchivo) {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo));
			for (Jugador j : jugadores) {
				bw.write(j.getNombre() + ";" + j.getPuntajeMaximo());
				bw.newLine();
			}
			bw.close();
			return true;
		} catch (IOException e) {
			System.out.println("[ERROR] No se pudo guardar Registros.txt: " + e.getMessage());
			return false;
		}
	}

	// ============================================================
	//  HELPERS
	// ============================================================

	public ArrayList<Monstruo> getMonstruos()           { return monstruos; }
	public ArrayList<Jugador>  getJugadores()           { return jugadores; }
	public ArrayList<Minijuego> getMinijuegos()         { return minijuegos; }
	public LinkedList<EntradaHistorial> getHistorial()  { return historial; }
	public ArrayList<Monstruo> getMonstruosDisponibles(){ return monstruosDisponibles; }

	public boolean hayMonstruos()     { return !monstruos.isEmpty(); }
	public boolean haySesionActiva()  { return jugadorActual != null; }

	// Convierte un String a int, lanza Exception si no es numerico
	private int parseInt(String valor, String campo) throws Exception {
		try {
			return Integer.parseInt(valor.trim());
		} catch (NumberFormatException e) {
			throw new Exception("valor no numerico en campo '" + campo + "': " + valor.trim());
		}
	}

	// Valida que un valor este dentro del rango permitido
	private int validarRango(int valor, int min, int max, String campo) throws Exception {
		if (valor < min || valor > max) {
			throw new Exception("campo '" + campo + "' fuera de rango [" + min + "-" + max + "]: " + valor);
		}
		return valor;
	}
}