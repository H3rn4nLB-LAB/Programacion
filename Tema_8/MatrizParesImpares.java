/* 8. Contar números pares e impares
   Desarrolla un programa que genere una matriz de 5 × 5 con números aleatorios entre 1 y 100.
   A continuación, deberá mostrar:
   La cantidad de números pares.
   La cantidad de números impares.
   El porcentaje de números pares respecto al total.
*/

import java.util.Random;

public class MatrizParesImpares {

	private static final int FILAS = 5;
	private static final int COLUMNAS = 5;

	public static void main(String[] args) {

		Random random = new Random();
		int[][] numeros = new int[FILAS][COLUMNAS];

		int pares = 0;
		int impares = 0;
		
		System.out.println("\nMatriz generada: ");
		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {
				
				numeros[i][j] = random.nextInt(100)+1;
				
				System.out.print(numeros[i][j] + " ");
				
				if(numeros[i][j] % 2 == 0) {
				       pares++;
				}else {
					impares++;
				}
			}
			System.out.println();
		}
		
		int totalElementos = FILAS * COLUMNAS;
		double porcentajePares = ((double)pares/impares)*100;
		
		System.out.println("\nCantidad de numeros pares: "+pares);
        System.out.println("\nCantidad de numeros impares: "+impares);
        System.out.printf("\nPorcentaje de numeros pares: %.2f%%\n", porcentajePares);
	}

}
