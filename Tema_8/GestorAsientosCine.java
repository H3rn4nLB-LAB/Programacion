/*  12. Gestión de asientos de un cine
    Desarrolla un programa que gestione la reserva de asientos de una sala de cine mediante una matriz de 8 × 10.
    Cada posición representará un asiento:
    
          0: asiento libre.
          1: asiento ocupado.
          
    El programa deberá permitir:
    - Mostrar el estado de la sala.
    - Reservar un asiento indicando su fila y columna.
    - Cancelar una reserva.
    - Contabilizar los asientos libres y ocupados.
 */

import java.util.Scanner;

public class GestorAsientosCine {

	private static final int FILAS = 8;
	private static final int COLUMNAS = 10;

	static boolean[][] asientos = new boolean[FILAS][COLUMNAS];

	public static void mostrarEstadoSala() {

		for (int i = 0; i < FILAS; i++) {
			System.out.print(i + "- ");
			for (int j = 0; j < COLUMNAS; j++) {
				if (asientos[i][j]) {
					System.out.print("1");
				} else {
					System.out.print("0");
				}
			}
			System.out.println();
		}

	}

	public static void reservarAsiento() {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Introduzca donde desea reservar su asiento.");

		System.out.print("Introduzca fila: ");
		int fila = scanner.nextInt();

		System.out.print("Introduzca columna: ");
		int columna = scanner.nextInt();

		if (asientos[fila][columna]) {
			System.err.println("Asiento ocupado");
		} else {
			asientos[fila][columna] = true;
			System.out.println("Reserva hecha con exito en [" + fila + "][" + columna + "]");
		}

	}

	public static void cancelarReserva() {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Introduzca donde desea cancelar su reserva.");

		System.out.print("Introduzca fila: ");
		int fila = scanner.nextInt();

		System.out.print("Introduzca columna: ");
		int columna = scanner.nextInt();

		if (asientos[fila][columna]) {
			asientos[fila][columna] = false;
			System.out.println("Reserva cancelada");
		} else {
			System.out.println("No hay reserva en el asiento [" + fila + "][" + columna + "]");
		}
	}

	public static void contarAsientos() {

		int libres = 0;
		int ocupados = 0;

		for (int i = 0; i < FILAS; i++) {
			for (int j = 0; j < COLUMNAS; j++) {
				if (asientos[i][j]) {
					ocupados++;
				} else {
					libres++;
				}
			}
		}

		System.out.println("Asientos libres: " + libres);
		System.out.println("Asientos ocupados: " + ocupados);

	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		int opcion;

		do {

			System.out.println("\n--- GESTOR DE ASIENTOS ---");
			System.out.println("1. Mostrar estado de la sala");
			System.out.println("2. Reservar asiento");
			System.out.println("3. Cancelar reserva");
			System.out.println("4. Contar asientos libres y ocupados");
			System.out.println("5. Salir");
			System.out.print("Elige una opcion: ");
			opcion = scanner.nextInt();

			switch (opcion) {

			case 1:
				mostrarEstadoSala();
				break;

			case 2:
				reservarAsiento();
				break;

			case 3:
				cancelarReserva();
				break;

			case 4:
				contarAsientos();
				break;

			case 5:
				System.out.println("Saliendo del programa...");
				break;

			default:
				System.out.println("Opcion no valida");

			}

		} while (opcion != 5);
	}
}
