/* 
 * Esta clase se encarga de mostrar el menú principal y presentar los resultados de 
 * las diferentes operaciones del programa   
 */

import java.util.Scanner;

public class Menu {
	
	public static void ImprimirMenu() {
		
		System.out.println("\nGESTOR DE TEMPERATURAS");
		System.out.println("1. Registrar temperaturas.");
		System.out.println("2. Temperatura media.");
		System.out.println("3. Mostrar la temperatura maxima.");
		System.out.println("4. Mostrar la temperatura minima.");
		System.out.println("5. Mostrar temperaturas superiores.");
		System.out.println("6. Salir");
		System.out.print("Elige una opcion: ");
	}
	
	
	public static void ImprimirTemperaturaMedia(double[] temperaturas) {
		
		System.out.println("La temperatura media de esta semana es "+Temperatura.ObtenerTemperaturaMedia(temperaturas)+" ºC");
	}
	
	public static void ImprimirTemperaturaMaxima(double[] temperaturas) {
		
		System.out.println("La temperatura maxima durante esta semana ha sido "+Temperatura.ObtenerTemperaturaMaxima(temperaturas)+" ºC");
		
	}
	
	public static void ImprimirTemperaturaMinima(double[] temperaturas) {
		
		System.out.println("La temperatura minima durante esta semana ha sido "+Temperatura.ObtenerTemperaturaMinima(temperaturas)+" ºC");
	}
	
	
	/* Solicita al usuario una temperatura de referencia y muestra
	 * los dias en los que se ha registrado una temperatura superior */
	public static void ImprimirTemperaturasSuperiores(double[] temperatuas, Scanner scanner) {
		
		System.out.print("Introduce la temperatura que deseas superar: ");
		
		
		double valor = scanner.nextDouble();
		
		
		//Se llama al metodo que busca los dias que superan esa temperatura.
		int diasSuperados = Temperatura.ObtenerTemperaturasSuperiores(temperatuas, valor);
		
		
		/* Se comprueba si algun dia ha superado la temperatura indicada
		 * Si ninguno la ha superado, se dice que no hay dias con temperaturas superiores */
		if(diasSuperados == 0) {
			
			System.out.println("Ningun dia ha superado los "+valor+" ºC");
		}
	}
}
