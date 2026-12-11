/* 14. Gestión de almacenes
Una empresa dispone de 3 almacenes, cada uno con 4 estanterías y 5 productos diferentes.
Utiliza una matriz tridimensional para almacenar las unidades disponibles de cada producto.
El programa deberá:
Permitir introducir las existencias de cada producto.
Mostrar las existencias de un almacén determinado.
Calcular las existencias totales de cada producto.
Identificar el almacén con mayor número de unidades.
Mostrar los productos cuyas existencias sean inferiores a 10 unidades.
*/

import java.util.Scanner;

public class GestorAlmacenes {

	private static final int ALMACENES = 3;
	private static final int ESTANTERIAS = 4;
	private static final int PRODUCTOS = 5;

	private static int[][][] stock = new int[ALMACENES][ESTANTERIAS][PRODUCTOS];

	public static void introducirExistencias() {
		Scanner scanner = new Scanner(System.in);

		for (int i = 0; i < ALMACENES; i++) {
			System.out.println("\n--- ALMACEN " + (i + 1) + " ---");

			for (int j = 0; j < ESTANTERIAS; j++) {
				System.out.println("--- Estanteria " + (j + 1) + " ---");

				for (int k = 0; k < PRODUCTOS; k++) {
					System.out.print("Unidades del producto " + (k + 1) + ": ");
					stock[i][j][k] = scanner.nextInt();
				}
			}
		}
	}

	public static void mostrarAlmacen() {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Introduce el numero de almacen: ");
		int numAlmacen = scanner.nextInt() - 1;

		if (numAlmacen < 0 || numAlmacen >= ALMACENES) {
			System.out.println("Almacen no valido");
			return;
		}

		System.out.println("\n--- EXISTENCIAS DEL ALMACÉN " + (numAlmacen + 1) + " ---");
		System.out.println("\tProd 1\tProd 2\tProd 3\tProd 4\tProd 5");

		for (int j = 0; j < ESTANTERIAS; j++) {
			System.out.println("Estanteria " + (j + 1) + ": \t");

			for (int k = 0; k < PRODUCTOS; k++) {
				System.out.print(stock[numAlmacen][j][k] + "\t");
			}
			System.out.println();
		}
	}

	public static void totalesPorProducto() {
		System.out.println("\n--- TOTAL DE UNIDADES POR PRODUCTO ---");

		for (int k = 0; k < PRODUCTOS; k++) {
			int totalProducto = 0;

			for (int i = 0; i < ALMACENES; i++) {

				for (int j = 0; j < ESTANTERIAS; j++) {
					totalProducto += stock[i][j][k];
				}
			}
			System.out.println("Producto " + (k + 1) + ": " + totalProducto + " unidades");
		}
	}

	public static void almacenConMasUnidades() {
		int maxUnidades = -1;
		int almacenMayor = 0;

		for (int i = 0; i < ALMACENES; i++) {
			int sumaAlmacen = 0;

			for (int j = 0; j < ESTANTERIAS; j++) {
				for (int k = 0; k < PRODUCTOS; k++) {
					sumaAlmacen += stock[i][j][k];
				}
			}
			System.out.println("Total Almacen " + (i + 1) + ": " + sumaAlmacen + " unidades");

			if (sumaAlmacen > maxUnidades) {
				maxUnidades = sumaAlmacen;
				almacenMayor = i;
			}
		}

		System.out.println("-> El almacén con más unidades es el Almacén " + (almacenMayor + 1) + " con " + maxUnidades
				+ " unidades.");
	}

	public static void productosBajoMinimos() {
		System.out.println("\n--- UBICACIONES CON MENOS DE 10 UNIDADES ---");
		boolean hayBajoStock = false;

		for (int i = 0; i < ALMACENES; i++) {
			for (int j = 0; j < ESTANTERIAS; j++) {
				for (int k = 0; k < PRODUCTOS; k++) {
					if (stock[i][j][k] < 10) {
						System.out.println("Almacén " + (i + 1) + " | Estantería " + (j + 1) + " | Producto " + (k + 1)
								+ " -> " + stock[i][j][k] + " uds\n");
						hayBajoStock = true;
					}
				}
			}
		}

		if (!hayBajoStock) {
			System.out.println("Todos los productos tienen 10 o mas unidades");
		}
	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		int opcion;

		do {

			System.out.println("\n--- GESTOR DE ALMACENES ---");
			System.out.println("1. Introducir existencias de cada producto");
			System.out.println("2. Mostrar existencias de un almacen");
			System.out.println("3. Calcular existencias totales de cada producto");
			System.out.println("4. Identificar almacen con mayor numero de unidades");
			System.out.println("5. Mostrar productos con menos de 10 unidades");
			System.out.println("6. Salir");
			System.out.print("Elige una opcion: ");
			opcion = scanner.nextInt();

			switch (opcion) {

			case 1:
				introducirExistencias();
				break;

			case 2:
				mostrarAlmacen();
				break;

			case 3:
				totalesPorProducto();
				break;

			case 4:
				almacenConMasUnidades();
				break;

			case 5:
				productosBajoMinimos();
				break;

			case 6:
				System.out.println("Saliendo del programa");
				break;

			default:
				System.out.println("Opcion no valida");
			}

		} while (opcion != 6);

	}

}
