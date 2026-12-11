/* 11. Gestión de notas de alumnos
Una academia necesita gestionar las notas de sus alumnos.
Utiliza una matriz bidimensional en la que las filas representen a los alumnos y las columnas a las asignaturas.
El programa deberá:
Solicitar las notas de 5 alumnos en 4 asignaturas.
Calcular la media de cada alumno.
Calcular la media de cada asignatura.
Identificar al alumno con la mejor media.
Mostrar las notas de todos los alumnos.
*/

import java.util.Scanner;

public class GestorNotas {

	private static final int FILAS = 5;
	private static final int COLUMNAS = 4;

	public static void solicitarNotas(double[][] notas, Scanner scanner) {

		for (int i = 0; i < FILAS; i++) {
			System.out.println("\n--- Notas del alumno " + (i + 1) + " ---");
			for (int j = 0; j < COLUMNAS; j++) {
				System.out.print("Introduce nota de la asignatura " + (j + 1) + ": ");
				notas[i][j] = scanner.nextDouble();
			}
		}
	}

	public static void mostrarNotas(double[][] notas) {
		System.out.println("\n--- TABLA DE NOTAS ---");
		for (int i = 0; i < FILAS; i++) {
			System.out.println("Alumno " + (i + 1) + ": ");
			for (int j = 0; j < COLUMNAS; j++) {
				System.out.print(notas[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static void calcularMediaAlumnos(double[][] notas) {
		System.out.println("\n--- MEDIA DE CADA ALUMNO ---");

		for (int i = 0; i < FILAS; i++) {
			double suma = 0;

			for (int j = 0; j < COLUMNAS; j++) {
				suma += notas[i][j];
			}

			double media = suma / COLUMNAS;
			System.out.println("Media del alumno " + (i + 1) + ": " + media);
		}
	}

	public static void calcularMediaAsignaturas(double[][] notas) {
		System.out.println("\n--- MEDIA DE CADA ASIGNATURA ---");

		for (int j = 0; j < COLUMNAS; j++) {
			double suma = 0;

			for (int i = 0; i < FILAS; i++) {
				suma += notas[i][j];
			}

			double media = suma / COLUMNAS;
			System.out.println("Media de la asignatura " + (j + 1) + ": " + media);
		}
	}

	public static void mostrarMejorAlumno(double[][] notas) {

		double mejorMedia = -1;
		int mejorAlumno = 0;

		for (int i = 0; i < FILAS; i++) {
			double suma = 0;

			for (int j = 0; j < COLUMNAS; j++) {
				suma += notas[i][j];
			}

			double media = suma / COLUMNAS;

			if (media > mejorMedia) {
				mejorMedia = media;
				mejorAlumno = i + 1;
			}
		}
		System.out.println("\nEl alumno con la mejor media es el alumno " + mejorAlumno + " con un " + mejorMedia);
	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		double[][] notas = new double[FILAS][COLUMNAS];
		int opcion;

		do {

			System.out.println("\n--- GESTOR DE NOTAS ---");
			System.out.println("1. Introducir notas de los alumnos");
			System.out.println("2. Mostrar notas de todos los alumnos");
			System.out.println("3. Calcular media de cada alumno");
			System.out.println("4. Calcular media de cada asignatura");
			System.out.println("5. Mostrar alumno con la mejor media");
			System.out.println("6. Salir");
			System.out.print("Elige una opcion: ");
			opcion = scanner.nextInt();

			switch (opcion) {

			case 1:
				solicitarNotas(notas, scanner);
				break;

			case 2:
				mostrarNotas(notas);
				break;

			case 3:
				calcularMediaAlumnos(notas);
				break;

			case 4:
				calcularMediaAsignaturas(notas);
				break;

			case 5:
				mostrarMejorAlumno(notas);
				break;

			case 6:
				System.out.println("Saliendo del programa...");
				break;

			default:
				System.out.println("Opcion no valida");

			}

		} while (opcion != 6);
	}
}
