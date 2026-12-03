/* 6. Diagonal principal y secundaria
   Crea un programa que solicite una matriz cuadrada de 5 × 5. Deberá calcular y mostrar:
   Los elementos de la diagonal principal.
   Los elementos de la diagonal secundaria.
   La suma de cada diagonal.
*/

import java.util.Scanner;

public class MatrizDiagonal {

	private static final int FILAS = 5;
	private static final int COLUMNAS = 5;

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		int[][] numeros = new int[FILAS][COLUMNAS];

		for (int i = 0; i < numeros.length; i++) {
			for (int j = 0; j < numeros[i].length; j++) {

				System.out.print("Introduce numero para la posicion [" + i + "][" + j + "]: ");
				numeros[i][j] = scanner.nextInt();

			}
		}

		int sumaPrincipal = 0;
		int sumaSecundaria = 0;
		int[] diagonalPrincipal = new int[numeros.length];
		int[] diagonalSecundaria = new int[numeros.length];

		for (int i = 0; i < numeros.length; i++) {

			sumaPrincipal += numeros[i][i];
			sumaSecundaria += numeros[i][numeros.length - 1 - i];

			diagonalPrincipal[i] = numeros[i][i];
			diagonalSecundaria[i] = numeros[i][numeros.length - 1 - i];
		}
 
		int sumaDiagonalPrincipal = 0;
		System.out.println("Diagonal principal: ");
		for (int i = 0; i < numeros.length; i++) {

			System.out.print(diagonalPrincipal[i]+", ");
			sumaDiagonalPrincipal += diagonalPrincipal[i];
		}
		System.out.println("\n La suma de la diagonal principal es: "+sumaDiagonalPrincipal);
		
		int sumaDiagonalSecundaria = 0;
		System.out.println("\nDiagonal secundaria: ");
		for (int i = 0; i < numeros.length; i++) {

			System.out.print(diagonalSecundaria[i]+", ");
			sumaDiagonalSecundaria += diagonalSecundaria[i];
		}
		System.out.println("\n La suma de la diagonal secundaria es: "+sumaDiagonalSecundaria);
	}

}

