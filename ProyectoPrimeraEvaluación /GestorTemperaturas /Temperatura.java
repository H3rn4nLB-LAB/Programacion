/*  Esta clase se encarga de gestionar las temperaturas registradas
 *  durante la semana y realizar las operaciones necesarias para
 *  obtener los diferentes resultados  */

import java.util.Scanner;

public class Temperatura {
	
	// Constante que establece el numero de dias de la semana
	public static final int NUM_DIAS = 7;
	

	public static double[] ObtenerTemperaturas(Scanner scanner) {

		double[] temperaturas = new double[NUM_DIAS];

		System.out.println("Registre las temperaturas de esta semana. ");

		
		// Este bucle recorre el array para solicitar una temperatura por cada dia de la semana.
		for (int i = 0; i < temperaturas.length; i++) {

			System.out.print("Temperatura del dia " + ObtenerDiaSemana(i) + ": ");
			temperaturas[i] = scanner.nextDouble(); // Guarda la temperatura introducida en la posicion correspondiente
		}

		System.out.println("Temperaturas registradas correctamente.");
		
		return temperaturas; // Devuelve el array con las temperaturas registradas
	}

	
	/*  Este metodo recibe una posicion del array y devuelve el nombre 
	 *  del dia de la semana que corresponde a esa posicio.
	 *  Necesario para el anterior método. */
	public static String ObtenerDiaSemana(int dia) {

		// Para relacionar cada posicion con un dia
		switch (dia) {

		case 0:
			return "Lunes";

		case 1:
			return "Martes";

		case 2:
			return "Miercoles";

		case 3:
			return "Jueves";

		case 4:
			return "Viernes";

		case 5:
			return "Sabado";

		case 6:
			return "Domingo";

		default:
			return "Desconocido";

		}

	}

	public static double ObtenerTemperaturaMedia(double[] temperaturas) {

		double sumaTemperaturas = 0; //Esta variable acumula la suma de todas las temperatuas

		
		// Se recorre el array para sumar todas las temperaturas
		for (int i = 0; i < temperaturas.length; i++) {

			sumaTemperaturas += temperaturas[i];
		}

		return sumaTemperaturas/temperaturas.length;

	}

	
	public static double ObtenerTemperaturaMaxima(double[] temperaturas) {

		// Inicializo la variable de la temperatura maxima con el primer valor del array
		double temperaturaMaxima = temperaturas[0];

		// Se comienza por la segunda posicion para comparar el resto de valores
		for (int i = 1; i < temperaturas.length; i++) {

			
			// Si encuentra una temperatura superior, actualiza la variable
			if (temperaturas[i] > temperaturaMaxima) {

				temperaturaMaxima = temperaturas[i];
			}

		}

		return temperaturaMaxima;

	}
	
	
	public static double ObtenerTemperaturaMinima(double[] temperaturas) {
		
		// Es lo mismo que en el método anterior, pero actualiza la variable al encontrar una temperatura inferior

		double temperaturaMinima = temperaturas[0];

		for (int i = 1; i < temperaturas.length; i++) {

			if (temperaturas[i] < temperaturaMinima) {

				temperaturaMinima = temperaturas[i];
			}

		}
		
		return temperaturaMinima;

	}
	
	
	/* Este metodo busca las temperaturas que superan un valor determinado.
	 * Muestra los dias correspondientes y devuelve cuantos dias lo superan  */
	public static int ObtenerTemperaturasSuperiores(double[] temperaturas, double valor) {
		
		int diasSuperados = 0; /* Esta variables es un contador que almacena
		                         el numero de dias que superan el valor indicado */
		
		
		// Recorre el array con las temperaturas registradas
		for(int i = 0; i < temperaturas.length; i++) {
			
			
			// Comprueba si la temperatura del dia supera el valor indicado.
			if(temperaturas[i] > valor) {
				
				System.out.println(ObtenerDiaSemana(i)+": "+temperaturas[i] +" ºC");
				
				diasSuperados++; // Si un dia tiene una temperatura superior al valor indicado, el contador aumenta.
			}
		}
		
		return diasSuperados; // Devuelve los dias con temperaturas superiores al valor indicado.
		
	}

}
