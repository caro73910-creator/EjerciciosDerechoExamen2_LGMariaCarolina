import java.util.Scanner;
public class Ejercicio3_CajeroLuz{
	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String continuar;
        double adeudo = 1000.00; 

        do {
		System.out.println("\n--- MENÚ CFE ---");
		System.out.println("1. Consulta");
            	System.out.println("2. Pago del mes");
            	System.out.println("3. Pago de adeudo");
            	System.out.println("4. Salir");
            	System.out.print("Opción: ");
            	int opcion = sc.nextInt();
		switch (opcion) {
			case 1: 
			System.out.println("Adeudo actual: $" + adeudo);
                    	break;
                	case 2: 
                    	System.out.println("Pagando servicio del mes... (Adeudo base: $" + adeudo + ")");
                    	break;
                	case 3: 
                    	System.out.println("Su adeudo es: $" + adeudo);
                    	if(adeudo > 0) {
                        System.out.println("Pagando adeudo...");
                        adeudo = 0;
		}
                System.out.println("Adeudo restante: $" + adeudo);
                break;
                	case 4:
                    	System.out.println("Saliendo...");
                    	break;
                	default:
                    	System.out.println("Opción inválida.");
            	}
		if (opcion == 4) break;
            	System.out.print("¿Desea continuar con otro servicio? (si/no): ");
            	continuar = sc.next();
        	} while (continuar.equalsIgnoreCase("si"));
        	System.out.println("Despedida: Gracias por usar el sistema.");
    	}
}