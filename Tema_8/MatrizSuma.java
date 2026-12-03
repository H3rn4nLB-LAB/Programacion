/*2. Suma de todos los elementos
  Crea un programa que genere una matriz de 4 × 5 con números enteros introducidos por el usuario. 
  El programa deberá calcular y mostrar la suma de todos sus elementos.
*/

import java.util.Scanner;

public class MatrizSuma {
	
	private static final int FILAS = 4;
	private static final int COLUMNAS = 5;

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int[][] numeros = new int[FILAS][COLUMNAS];
		
		int sumaTotal = 0;
		
		for(int i = 0; i < numeros.length; i++) {
			for(int j = 0; j < numeros[i].length; j++) {		
				
				System.out.print("Introduce numero para la posicion ["+i+"]["+j+"]: ");
				numeros[i][j] = scanner.nextInt();
				sumaTotal += numeros[i][j];
				
			}
		}
		
		System.out.println("La suma total de los valores es: "+sumaTotal);

	}

}
