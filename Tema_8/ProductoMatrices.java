/* 9. Multiplicación de dos matrices
   Crea un programa que permita introducir dos matrices de dimensiones 3 × 3 y calcule su producto matricial.
   El programa deberá mostrar las dos matrices originales y la matriz resultante.
*/

import java.util.Scanner;

public class ProductoMatrices {
		
		private static final int FILAS = 3;
		private static final int COLUMNAS = 3;
		
		private static void mostrarMatriz(int[][] matriz) {
			for(int i = 0; i < matriz.length; i++) {
				for(int j = 0; j<matriz[i].length; j++) {
					System.out.printf("%4d", matriz[i][j]);
				}
				System.out.println();
			}
		}

		public static void main(String[] args) {
			
			Scanner scanner = new Scanner(System.in);

			int[][] matrizA = new int[FILAS][COLUMNAS];
			int[][] matrizB= new int[FILAS][COLUMNAS];
			int[][] resultado = new int[FILAS][COLUMNAS];
			
			System.out.println("---Introduce los valores de la matriz A---");
			for(int i = 0; i < FILAS; i++) {
				for(int j = 0; j < COLUMNAS; j++) {
					System.out.print("Introduce numero para la posicion [" + i + "][" + j + "]: ");
					matrizA[i][j] = scanner.nextInt();
				}
			}
			
			System.out.println("\n---Introduce los valores de la matriz B---");
			for(int i = 0; i < FILAS; i++) {
				for(int j = 0; j < COLUMNAS; j++) {
					System.out.print("Introduce numero para la posicion [" + i + "][" + j + "]: ");
					matrizB[i][j] = scanner.nextInt();
				}
			}
			
			for(int i = 0; i < FILAS; i++) {
				for(int j = 0; j < COLUMNAS; j++) {
					for(int k = 0; k < COLUMNAS; k++) {
						resultado[i][j] += matrizA[i][k]* matrizB[k][j];
					}
				}
			}
			
			System.out.println("\nMatriz A:");
			mostrarMatriz(matrizA);
			
			System.out.println("\nMatriz B:");
			mostrarMatriz(matrizB);
			
			System.out.println("\nMatriz resultante (A * B):");
			mostrarMatriz(resultado);	
	}
}
