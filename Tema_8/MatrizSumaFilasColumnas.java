/* 4. Suma de filas y columnas
   Crea un programa que trabaje con una matriz de 4 × 4. Deberá calcular y mostrar:
   La suma de cada fila.
   La suma de cada columna.
   La suma total de todos los elementos. 
*/

import java.util.Scanner;

public class MatrizSumaFilasColumnas {

	private static final int FILAS = 4;
	private static final int COLUMNAS = 4;

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		int[][] numeros = new int[FILAS][COLUMNAS];

		int sumaTotal = 0;

		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {

				System.out.print("Introduce numero para la posicion [" + i + "][" + j + "]: ");
				numeros[i][j] = scanner.nextInt();
				sumaTotal += numeros[i][j];

			}
		}

		for (int i = 0; i < numeros.length; i++) {
			int sumaFila = 0;

			for (int j = 0; j < numeros[i].length; j++) {
				sumaFila += numeros[i][j];
			}
			System.out.println("La suma total de la fila " + i + " es: " + sumaFila);
		}

		for (int j = 0; j < COLUMNAS; j++) {
			int sumaColumna = 0;

			for (int i = 0; i < FILAS; i++) {
				sumaColumna += numeros[i][j];
			}
			System.out.println("La suma total de la columna " + j + " es: " + sumaColumna);
		}

		System.out.println("La suma total de los valores es: " + sumaTotal);

	}

}
