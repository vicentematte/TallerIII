// Vicente Augusto Matte Barraza - 21.753.089-K - ITI
//
// Taller 03: Spooky Season
// II Semestre 2026

package taller03;

import java.util.*;

public class Main {

	static Scanner input = new Scanner(System.in);
	static Sistema sistema = new Sistema();

	public static void main(String[] args) {

		System.out.println("Cargando archivos...");

		// R1: Carga de datos
		int mCargados = sistema.cargarMonstruos("Monstruos.txt");
		System.out.println(" > " + mCargados + " monstruos cargados desde Monstruos.txt");

		int jCargados = sistema.cargarJugadores("Registros.txt");
		System.out.println(" > " + jCargados + " jugadores cargados desde Registros.txt");

		// Si no hay monstruos, el programa termina
		if (!sistema.hayMonstruos()) {
			System.out.println("[ERROR] No se cargo ningun monstruo valido. El programa no puede continuar.");
			input.close();
			return;
		}

		// Bucle principal: inicio de sesion -> menu -> terminar sesion -> repetir
		boolean continuar = true;
		while (continuar) {
			// R2: Inicio de sesion
			String nombre = pedirNombre();
			if (nombre == null) break;

			System.out.println();
			String bienvenida = sistema.iniciarSesion(nombre);
			System.out.println(bienvenida);

			// R3: Menu principal
			boolean enSesion = true;
			while (enSesion) {
				System.out.println();
				System.out.println("------ MENU PRINCIPAL (" + nombre + ") ------");
				System.out.println("1) Jugar un minijuego");
				System.out.println("2) Ver catalogo de monstruos");
				System.out.println("3) Ver historial de la sesion");
				System.out.println("4) Ver ranking de jugadores");
				System.out.println("5) Terminar sesion");
				System.out.println("6) Salir");
				System.out.print("> ");

				int opcion = leerEntero();

				switch (opcion) {
				case 1:
					opcionJugarMinijuego();
					break;
				case 2:
					// R5: Ver catalogo de monstruos
					System.out.println();
					System.out.println(sistema.mostrarCatalogo());
					break;
				case 3:
					// R6: Ver historial de la sesion
					System.out.println();
					System.out.println(sistema.mostrarHistorial());
					break;
				case 4:
					// R7: Ver ranking de jugadores
					System.out.println();
					System.out.println(sistema.mostrarRanking());
					break;
				case 5:
					// R8: Terminar sesion
					String resultado = sistema.terminarSesion();
					System.out.println();
					System.out.println(resultado);
					sistema.guardarRegistros("Registros.txt");
					System.out.println("Registros guardados en Registros.txt.");
					enSesion = false;
					break;
				case 6:
					// R9: Salir (aplica R8 primero)
					String resSalir = sistema.terminarSesion();
					System.out.println();
					System.out.println(resSalir);
					sistema.guardarRegistros("Registros.txt");
					System.out.println("Registros guardados en Registros.txt.");
					enSesion = false;
					continuar = false;
					break;
				default:
					System.out.println("[!] Opcion fuera de rango. Intente nuevamente.");
				}
			}
		}

		input.close();
	}

	// =====================================================
	//  R2: Pedir nombre de usuario (no vacio, sin ';')
	// =====================================================
	private static String pedirNombre() {
		System.out.println();
		System.out.println("=========================================");
		System.out.println("             SPOOKY SEASON");
		System.out.println("=========================================");

		while (true) {
			System.out.print("Ingrese su nombre de usuario: ");
			String nombre;
			try {
				nombre = input.nextLine().trim();
			} catch (NoSuchElementException e) {
				return null;
			}

			if (nombre.isEmpty()) {
				System.out.println("[!] El nombre no puede estar vacio.");
				continue;
			}
			if (nombre.contains(";")) {
				System.out.println("[!] El nombre no puede contener el caracter ';'.");
				continue;
			}
			return nombre;
		}
	}

	// =====================================================
	//  R4: Jugar un minijuego
	// =====================================================
	private static void opcionJugarMinijuego() {
		System.out.println();

		// Paso 1: Listar minijuegos
		System.out.println(sistema.listarMinijuegosConEstado());
		System.out.print("> ");
		int numMinijuego = leerEntero();

		if (numMinijuego == 0) return;
		if (numMinijuego < 1 || numMinijuego > 4) {
			System.out.println("[!] Opcion fuera de rango. Intente nuevamente.");
			return;
		}
		int idxMinijuego = numMinijuego - 1;

		if (sistema.minijuegoYaJugado(idxMinijuego)) {
			System.out.println("[!] Ya jugaste " + sistema.getMinijuegos().get(idxMinijuego).getNombre() + " en esta sesion.");
			return;
		}

		// Paso 2: Listar monstruos disponibles
		System.out.println();
		System.out.println(sistema.getMinijuegos().get(idxMinijuego).getNombre() + ": "
				+ sistema.getMinijuegos().get(idxMinijuego).getDescripcion());
		System.out.println();

		String listaMonstruos = sistema.listarMonstruosDisponibles();
		if (listaMonstruos == null) {
			System.out.println("[!] No quedan monstruos disponibles.");
			return;
		}
		System.out.println(listaMonstruos);
		System.out.print("> ");
		int numMonstruo = leerEntero();

		if (numMonstruo == 0) return;

		Monstruo monstruo = sistema.getMonstruoDisponible(numMonstruo - 1);
		if (monstruo == null) {
			System.out.println("[!] Opcion fuera de rango. Intente nuevamente.");
			return;
		}

		// Paso 3: Mostrar potencial
		double potencial = sistema.calcularPotencial(idxMinijuego, monstruo);
		System.out.println();
		System.out.println("Te comes un dulce de dudosa procedencia...");
		System.out.printf("Potencial para %s: %.2f\n", sistema.getMinijuegos().get(idxMinijuego).getNombre(), potencial);

		// Paso 4: Elegir habilidad (instanceof para detectar)
		System.out.println();
		System.out.println("¿Quieres usar una habilidad?");
		ArrayList<String> habilidadesNombres = new ArrayList<>();
		ArrayList<String> habilidadesAcciones = new ArrayList<>();

		int numHab = 1;
		if (monstruo instanceof Mordedor) {
			System.out.println(numHab + ") Morder");
			habilidadesNombres.add("Mordedor");
			habilidadesAcciones.add("Morder");
			numHab++;
		}
		if (monstruo instanceof Volador) {
			System.out.println(numHab + ") Volar");
			habilidadesNombres.add("Volador");
			habilidadesAcciones.add("Volar");
			numHab++;
		}
		if (monstruo instanceof Regenerable) {
			System.out.println(numHab + ") Regenerarse");
			habilidadesNombres.add("Regenerable");
			habilidadesAcciones.add("Regenerarse");
			numHab++;
		}
		if (monstruo instanceof Furioso) {
			System.out.println(numHab + ") Enfurecerse");
			habilidadesNombres.add("Furioso");
			habilidadesAcciones.add("Enfurecerse");
			numHab++;
		}
		System.out.println("0) No usar habilidad");
		System.out.print("> ");
		int habElegida = leerEntero();

		String habUsada = "Ninguna";
		boolean efectiva = false;
		String habPremiada = sistema.getHabilidadPremiada(idxMinijuego);

		if (habElegida >= 1 && habElegida <= habilidadesNombres.size()) {
			String interfazNombre = habilidadesNombres.get(habElegida - 1);
			habUsada = habilidadesAcciones.get(habElegida - 1);

			// Ejecutar y mostrar mensaje de habilidad (cast a interfaz)
			String mensajeHab = "";
			switch (interfazNombre) {
			case "Mordedor":
				mensajeHab = ((Mordedor) monstruo).morder();
				break;
			case "Volador":
				mensajeHab = ((Volador) monstruo).volar();
				break;
			case "Regenerable":
				mensajeHab = ((Regenerable) monstruo).regenerarse();
				break;
			case "Furioso":
				mensajeHab = ((Furioso) monstruo).enfurecerse();
				break;
			}
			System.out.println(mensajeHab);

			// Verificar si la habilidad coincide con la premiada del minijuego
			if (interfazNombre.equals(habPremiada)) {
				efectiva = true;
				System.out.println("¡La habilidad fue efectiva! Puntaje x1.5");
			} else {
				System.out.println("La habilidad no tuvo efecto en este minijuego.");
			}
		}

		// Paso 5: Calcular puntaje
		int puntaje = sistema.ejecutarMinijuego(idxMinijuego, monstruo, habUsada, efectiva);

		System.out.println();
		System.out.println(">> Puntaje obtenido: " + puntaje + " puntos");
	}

	// =====================================================
	//  UTILIDAD DE ENTRADA
	// =====================================================

	// Lee un entero del teclado. Si no es numerico, retorna -1
	private static int leerEntero() {
		try {
			String linea = input.nextLine().trim();
			return Integer.parseInt(linea);
		} catch (NumberFormatException e) {
			System.out.println("[!] Debe ingresar un numero. Intente nuevamente.");
			return -1;
		} catch (NoSuchElementException e) {
			return 0;
		}
	}
}