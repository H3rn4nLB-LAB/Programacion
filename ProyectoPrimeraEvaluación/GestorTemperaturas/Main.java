import java.util.Scanner;

/* Clase principal del programa "Gestor de Temperaturas".
 * Contiene el método main y controla el funcionamiento
 * general de la aplicacion mediante un menu de opciones */

public class Main {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		double[] temperaturas = new double[Temperatura.NUM_DIAS];

		// Variable que indica si el usuario ya ha registrado las temperaturas.
		boolean temperaturasRegistradas = false;

		// Variable que almacena la opcion seleccionada en el menu.
		int opcion = 0;

		do {

			// Se muestran las opciones disponibles
			Menu.ImprimirMenu();

			// Se recoge la opcion introducida por el usuario
			opcion = scanner.nextInt();

			/*
			 * Este if-else es para comprobar si se han registrado antes las temperaturas.
			 * Si no se han registrado anteriormente, se muestra un mensaje que dice al
			 * usuario para registrar primero las temperaturas.
			 */
			if (!temperaturasRegistradas && opcion != 1 && opcion != 6) {
				System.err.println("Primero se deben registrar las temperaturas");
			} else {
				switch (opcion) {

				case 1:

					// Se registran las temperaturas de los siete dias
					temperaturas = Temperatura.ObtenerTemperaturas(scanner);

					// Indico que ya existen temperaturas registradas
					temperaturasRegistradas = true;
					break;

				case 2:

					Menu.ImprimirTemperaturaMedia(temperaturas);
					break;

				case 3:

					Menu.ImprimirTemperaturaMaxima(temperaturas);
					break;

				case 4:

					Menu.ImprimirTemperaturaMinima(temperaturas);
					break;

				case 5:

					Menu.ImprimirTemperaturasSuperiores(temperaturas, scanner);
					break;

				case 6:

					// Se muestra el mensaje antes de finalizar el programa
					System.out.println("Saliendo del programa...");

					break;

				default:

					// Informa al usuario si introduce una opcion que no existe.
					System.out.println("Opcion incorrecta");

					break;

				}

			}

		} while (opcion != 6); // Se repite el menu hasta que el usuario seleccione la opcion de salir.

	}

}
