/* 13. Gestión de temperaturas de una semana
   Una estación meteorológica registra las temperaturas de tres ciudades durante siete días.
   Utiliza una matriz tridimensional o una estructura de matrices que permita almacenar estos datos.
   
   El programa deberá calcular:
   
   - La temperatura media de cada ciudad.
   - La temperatura máxima y mínima de cada ciudad.
   - El día con la temperatura más alta.
   - La temperatura media de todas las ciudades durante la semana.
*/

import java.util.Scanner;

public class GestorTemperaturas {

	private static final int CIUDADES = 3;
	private static final int NUM_DIAS = 7;

	private static double[][] temperaturas = new double[CIUDADES][NUM_DIAS];
	private static String[] nombresDias = { "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo" };

	public static void rellenarDatos() {

		double minTemp = 5.0;
		double maxTemp = 35.0;

		for (int i = 0; i < CIUDADES; i++) {

			for (int j = 0; j < NUM_DIAS; j++) {
				double aleatorio = minTemp + (Math.random() * (maxTemp - minTemp));
				temperaturas[i][j] = Math.round(aleatorio * 10.0) / 10.0;
			}
		}

	}

	public static void mostrarTabla() {
		System.out.println("---TEMPERATURAS REGISTRADAS (ºC) ---");
		System.out.print("         ");

		for (String dia : nombresDias) {
			System.out.printf("%-7s", dia);
		}
		System.out.println();

		for (int i = 0; i < CIUDADES; i++) {
			System.out.print("Ciudad " + (i + 1) + ": ");
			for (int j = 0; j < NUM_DIAS; j++) {
				System.out.printf("%-7.1f", temperaturas[i][j]);
			}
			System.out.println();
		}
	}

	public static void temperaturaMedia() {

		System.out.println("\n--- MEDIA POR CIUDAD ---");

		for (int i = 0; i < CIUDADES; i++) {
			double temperaturaTotal = 0;

			for (int j = 0; j < NUM_DIAS; j++) {
				temperaturaTotal += temperaturas[i][j];
			}
			System.out.print("La temperatura media de la ciudad " + i + " es: " + temperaturaTotal / NUM_DIAS + "\n");
		}
	}

	public static void maxMinPorCiudad() {

		System.out.println("\n--- MÁXIMA Y MÍNIMA POR CIUDAD ---");

		for (int i = 0; i < CIUDADES; i++) {
			double max = temperaturas[i][0];
			double min = temperaturas[i][0];

			for (int j = 0; j < NUM_DIAS; j++) {

				if (temperaturas[i][j] > max) {
					max = temperaturas[i][j];

				} else if (temperaturas[i][j] < min) {
					min = temperaturas[i][j];
				}
			}
			System.out.print("Ciudad " + (i + 1) + " -> MAX: " + max + "ºC | MIN: " + min + "ºC\n");
		}
	}

	public static void diaTemperaturaMasAlta() {

		System.out.println("\n--- RECORD DE TEMPERATURA ---");
		double maxGlobal = temperaturas[0][0];
		int diaMax = 0;
		int ciudadMax = 0;

		for (int i = 0; i < CIUDADES; i++) {

			for (int j = 0; j < NUM_DIAS; j++) {
				if (temperaturas[i][j] > maxGlobal) {
					maxGlobal = temperaturas[i][j];
					diaMax = j;
					ciudadMax = i;
				}
			}
		}
		System.out.println("La temperatura más alta fue el " + nombresDias[diaMax] + " en la Ciudad " + (ciudadMax + 1)
				+ " (" + maxGlobal + "°C)\n.");
	}

	public static void temperaturaMediaTotal() {

		System.out.println("\n--- MEDIA GLOBAL ---");

		double temperaturaTotal = 0;

		for (int i = 0; i < CIUDADES; i++) {
			for (int j = 0; j < NUM_DIAS; j++) {
				temperaturaTotal += temperaturas[i][j];
			}
		}
		System.out.print("La temperatura media total es: " + temperaturaTotal / (CIUDADES * NUM_DIAS) + "\n");
	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		int opcion;

		rellenarDatos();

		do {

			System.out.println("\n--- GESTOR DE TEMPERATURAS ---");
			System.out.println("1. Mostrar tabla de temperaturas");
			System.out.println("2. Calcular temperatura media de cada ciudad");
			System.out.println("3. Calcular temperatura maxima y minima de cada ciudad");
			System.out.println("4. Mostrar dia con la temperatura mas alta");
			System.out.println("5. Calcular temperatura media global");
			System.out.println("6. Salir");
			System.out.print("Elige una opcion: ");
			opcion = scanner.nextInt();

			switch (opcion) {

			case 1:
				mostrarTabla();
				break;

			case 2:
				temperaturaMedia();
				break;

			case 3:
				maxMinPorCiudad();
				break;

			case 4:
				diaTemperaturaMasAlta();
				break;

			case 5:
				temperaturaMediaTotal();
				break;

			case 6:
				System.out.println("Saliendo del programa");
				break;

			default:
				System.out.println("Opcion no valida");
			}

		} while (opcion != 6);
	}
}
