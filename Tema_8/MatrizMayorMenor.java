/* 3. Buscar el número mayor y el menor
   Diseña un programa que solicite los valores de una matriz de 3 × 4. Una vez completada, deberá mostrar:
   El número mayor.
   El número menor.
   La posición (fila y columna) en la que se encuentran.
*/

import java.util.Scanner;

public class MatrizMayorMenor {
	
	private static final int FILAS = 3;
	private static final int COLUMNAS = 4;

	public static void main(String[] args) {
		
        Scanner scanner = new Scanner(System.in);
		
		int[][] numeros = new int[FILAS][COLUMNAS];
		
		for(int i = 0; i < numeros.length; i++) {
			for(int j = 0; j < numeros[i].length; j++) {		
				
				System.out.print("Introduce numero para la posicion ["+i+"]["+j+"]: ");
				numeros[i][j] = scanner.nextInt();
				
			}
		}
		
		int mayor = numeros[0][0];
		int menor = numeros[0][0];
		String posicionMayor = "[0][0]";
		String posicionMenor = "[0][0]";
		
		for(int i = 0; i < numeros.length; i++) {
			for(int j = 0; j < numeros[i].length; j++) {		
		
				if(numeros[i][j] > mayor) {
					mayor = numeros[i][j];
					posicionMayor = "["+i+"]["+j+"]";
				}
				
				if(numeros[i][j] < menor) {
					menor = numeros[i][j];
					posicionMenor = "["+i+"]["+j+"]";
				}
				
			}
		}
		
		System.out.println("El numero mayor es: "+mayor+" y se encuentra en la posicion "+posicionMayor);
		System.out.println("El numero menor es: "+menor+" y se encuentra en la posicion "+posicionMenor);

	}

}
