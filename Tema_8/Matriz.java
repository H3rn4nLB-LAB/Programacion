/* 1. Rellenar y mostrar una matriz
   Desarrolla un programa que solicite al usuario las dimensiones de una matriz bidimensional 
   de números enteros. A continuación, deberá pedir los valores de cada posición y
   mostrar la matriz completa por pantalla.
*/

import java.util.Scanner;

public class Matriz {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Introduce el numero de filas: ");
		int filas = scanner.nextInt();

		System.out.print("Introduce el numero de columnas: ");
		int columnas = scanner.nextInt();

		int[][] matriz = new int[filas][columnas];

		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.print("Introduce el valor para [" + i + "][" + j + "]: ");
				matriz[i][j] = scanner.nextInt();
			}
		}

		System.out.println("\nMatriz resultante: ");
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
	}
}
