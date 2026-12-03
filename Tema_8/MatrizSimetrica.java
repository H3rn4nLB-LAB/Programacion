/*  7. Comprobar si una matriz es simétrica
    Diseña un programa que solicite una matriz cuadrada de dimensiones 4 × 4 y determine si es simétrica.
    Una matriz es simétrica cuando los elementos situados en posiciones opuestas respecto a la diagonal principal son iguales.
*/

import java.util.Scanner;

public class MatrizSimetrica {
	
	private static final int FILAS = 4;
	private static final int COLUMNAS = 4;

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		int[][] numeros = new int[FILAS][COLUMNAS];
		
		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {

				System.out.print("Introduce numero para la posicion [" + i + "][" + j + "]: ");
				numeros[i][j] = scanner.nextInt();

			}
		}
		
		System.out.println("\nMatriz introducida: ");
		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {
				System.out.print(numeros[i][j] + " ");
			}
			System.out.println();
		}
		
		
		boolean esSimetrica = true;
		
		for(int i = 0; i < numeros.length && esSimetrica; i++) {
			for(int j = 0; j < numeros[i].length && esSimetrica; j++) {
				if(numeros[i][j] != numeros[j][i]) {
					esSimetrica = false;
				}
			}
		}
		
		if(esSimetrica) {
			System.out.println("La matriz ES simetrica");
		} else {
			System.out.println("La matriz NO es simetrica");
		}
	}
}
