import java.util.Scanner;

public class TresEnRaya {

	private static final int FILAS = 3;
	private static final int COLUMNAS = 3;

	// Inicializa el tablero con espacios vacios (guiones)
	public static void crearTableroVacio(char[][] tablero) {
		for (int i = 0; i < FILAS; i++) {
			for (int j = 0; j < COLUMNAS; j++) {
				tablero[i][j] = '-';
			}
		}
	}

	// Muestra el tablero actual
	public static void mostrarTablero(char[][] tablero) {
		System.out.println("\nTablero actual: ");
		for (int i = 0; i < FILAS; i++) {
			for (int j = 0; j < COLUMNAS; j++) {
				System.out.print(tablero[i][j] + " ");
			}
			System.out.println();
		}
	}

	// Comprueba si hay ganador cuando hay tres marcas iguales en fila, columna o
	// diagonal
	public static boolean comprobarGanador(char[][] tablero, char jugador) {

		// Comprueba las filas
		for (int i = 0; i < FILAS; i++) {
			if (tablero[i][0] == jugador && tablero[i][1] == jugador && tablero[i][2] == jugador) {
				return true;
			}
		}

		// Comprueba las columnas
		for (int j = 0; j < COLUMNAS; j++) {
			if (tablero[0][j] == jugador && tablero[1][j] == jugador && tablero[2][j] == jugador) {
				return true;
			}
		}

		// Comprueba la diagonal principal
		if (tablero[0][0] == jugador && tablero[1][1] == jugador && tablero[2][2] == jugador) {
			return true;
		}

		// Comprueba la diagonal secundaria
		if (tablero[0][2] == jugador && tablero[1][1] == jugador && tablero[2][0] == jugador) {
			return true;
		}

		return false;
	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		char[][] tablero = new char[FILAS][COLUMNAS];
		char jugadorActual = 'X';
		boolean hayGanador = false;
		int turnosJugados = 0;

		crearTableroVacio(tablero);

		// Bucle principal del juego
		while (!hayGanador && turnosJugados < FILAS * COLUMNAS) {

			mostrarTablero(tablero);
			System.out.println("\n Turno del jugador: " + jugadorActual);

			int fila, columna;
			boolean posicionValida = false;

			// Pide las coordenadas para que el usuario elija una casilla
			do {
				System.out.print("Introduce fila (0, 1 o 2): ");
				fila = scanner.nextInt();
				System.out.print("Introduce columna (0, 1 o 2): ");
				columna = scanner.nextInt();

				if (fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS) {
					if (tablero[fila][columna] == '-') {
						posicionValida = true;
					} else {
						System.out.println("Casilla ocupada");
					}
				} else {
					System.out.println("Coordenadas no validas. Están fuera del rango");
				}

			} while (!posicionValida);

			// Coloca la ficha y suma el turno
			tablero[fila][columna] = jugadorActual;
			turnosJugados++;

			// Comprueba si algun movimiento gana la partida
			if (comprobarGanador(tablero, jugadorActual)) {
				hayGanador = true;
				mostrarTablero(tablero);
				System.out.println("\nFelicidades!!!! Ha ganado el jugador " + jugadorActual);
			} else {

				// Cambio de turno
				if (jugadorActual == 'X') {
					jugadorActual = 'O';
				} else {
					jugadorActual = 'X';
				}
			}
		}

		// Si el tablero esta lleno y nadie ha ganado, es empatr
		if (!hayGanador) {
			mostrarTablero(tablero);
			System.out.println("EMPATE. El tablero esta lleno");
		}

	}
}
