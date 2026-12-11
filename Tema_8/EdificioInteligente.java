/*15. Simulación de un edificio inteligente
      Desarrolla un programa para gestionar la iluminación de un edificio de tres plantas, 
      con cuatro habitaciones por planta y dos sensores de iluminación por habitación.
      Utiliza una matriz tridimensional para almacenar los valores de los sensores.
      El programa deberá:
      - Introducir los valores de luminosidad de cada sensor (entre 0 y 100).
      - Mostrar los valores registrados en cada planta.
      - Calcular la luminosidad media de cada habitación.
      - Identificar las habitaciones con luminosidad media inferior a 30.
      - Calcular la luminosidad media de todo el edificio.  
*/

import java.util.Scanner;

public class EdificioInteligente {
	
	private static final int PLANTAS = 3;
    private static final int HABITACIONES = 4;
    private static final int SENSORES = 2;
    
    private static int[][][] sensores = new int[PLANTAS][HABITACIONES][SENSORES];
    
    public static void introducirValores() {
    	Scanner scanner = new Scanner(System.in);
    	
    	for(int i = 0; i < PLANTAS; i++) {
    		System.out.println("\n--- PLANTA "+(i+1)+" ---");
    		
    		for(int j = 0; j < HABITACIONES; j++) {
    			System.out.println("--- Habitacion "+(j+1)+" ---");
    			
    			for(int k = 0; k < SENSORES; k++) {
    				int valor;
    				
    				do {
    				System.out.print("Sensor "+(k+1)+" (0-100): ");
    				valor = scanner.nextInt();
    				
    				if(valor < 0 || valor > 100) {
    					System.out.println("Error, valor no valido");
    				}
    				
    				}while(valor < 0 || valor > 100);
    				
    				sensores[i][j][k] = valor;
    			}
    		}
    	}
    }
    
    
    public static void mostrarValoresPorPlanta() {
        System.out.println("\n--- VALORES DE LUMINOSIDAD DEL EDIFICIO ---");
    	
    	for(int i = 0; i < PLANTAS; i++) {
			System.out.println("\nPLANTA "+(i+1)+": ");
			
			for(int j = 0; j < HABITACIONES; j++) {
				System.out.println("Habitacion "+(j+1)+": ");
				System.out.println("Sensor 1 = "+sensores[i][j][0]+" | Sensor 2 = "+sensores[i][j][1]);
			}
        }
    }
    
    public static void mediaPorHabitacion() {
    	System.out.println("\n--- LUMINOSIDAD MEDIA POR HABITACION ---");
    	
    	for(int i = 0; i < PLANTAS; i++) {
    		System.out.println("\nPLANTA "+(i+1)+": ");
    		
    		for(int j = 0; j < HABITACIONES; j++) {
    		
    			double suma = 0;
    			
    			for(int k = 0; k < SENSORES; k++) {
 
    				suma += sensores[i][j][k];
    			}
    			double media = suma / SENSORES;
    			System.out.println("Habitacion "+(j+1)+"->"+media);
    		}
    	}
    }
    
    public static void habitacionesBajaLuminosidad() {
    	System.out.println("\n--- HABITACIONES CON LUMINISIDAD MEDIA < 30 ---");
    	boolean hayBajaLuz = false;
    	
    	for(int i = 0; i < PLANTAS; i++) {	
    		for(int j = 0; j < HABITACIONES; j++) {
 
    			double suma = 0;
    			
    			for(int k = 0; k < SENSORES; k++) {
    				suma += sensores[i][j][k];
    			}
    			double media = suma / SENSORES;
    			
    			if(media < 30){
    				System.out.println("Planta "+(i+1)+" | Habitacion "+(j+1)+" ->Media: "+media);
    				hayBajaLuz = true;
    			}
    		}
    	}
    	
    	if(!hayBajaLuz) {
    		System.out.println("Todas las habitaciones tienen una luminosidad media de 30 o superior");
    	}
    }
    
    public static void mediaTotalEdificio() {
    	double sumaTotal = 0;
    	int totalSensores = PLANTAS * HABITACIONES * SENSORES;
    	
    	for(int i = 0; i < PLANTAS; i++) {	
    		for(int j = 0; j < HABITACIONES; j++) {
    			for(int k = 0; k < SENSORES; k++) {
    				sumaTotal += sensores[i][j][k];
    			}
    		}
    	}
    	
    	System.out.println("\n--- LUMINOSIDAD MEDIA DEL EDIFICIO ---");
    	System.out.println("Media global: "+(sumaTotal/totalSensores));
    }

	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		int opcion;
		
		do {
			System.out.println("\n--- EDIFICIO INTELIGENTE ---");
			System.out.println("1. Introducir valores de los sensores");
			System.out.println("2. Mostrar valores registrados en cada planta");
			System.out.println("3. Calcular luminosidad media de cada habitacion");
			System.out.println("4. Identificar habitaciones con luminosidad media < 30");
			System.out.println("5. Calcular luminosidad media de todo el edificio");
			System.out.println("6. Salir");
			System.out.print("Elige una opcion: ");
			opcion = scanner.nextInt();

			switch (opcion) {

			case 1:
				introducirValores();
				break;

			case 2:
				mostrarValoresPorPlanta();
				break;

			case 3:
				mediaPorHabitacion();
				break;

			case 4:
				habitacionesBajaLuminosidad();
				break;

			case 5:
				mediaTotalEdificio();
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
