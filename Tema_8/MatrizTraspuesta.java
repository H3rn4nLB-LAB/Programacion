/*  5. Matriz transpuesta
    Desarrolla un programa que solicite una matriz de dimensiones 3 × 4 y genere su matriz transpuesta. 
    Recuerda que la matriz transpuesta intercambia las filas por las columnas.
*/

import java.util.Scanner;

public class MatrizTraspuesta {

	private static final int FILAS = 3;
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

		int[][] traspuesta = new int[COLUMNAS][FILAS];

		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {

				traspuesta[j][i] = numeros[i][j];

			}
		}

		System.out.println("\nMatriz original: ");
		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {
				System.out.print(numeros[i][j] + " ");
			}
			System.out.println();
		}

		System.out.println("\nMatriz traspuesta: ");
		for (int i = 0; i < traspuesta.length; i++) {
			for (int j = 0; j < traspuesta[i].length; j++) {

				System.out.print(traspuesta[i][j] + " ");

			}
			System.out.println();
		}

	}

}
