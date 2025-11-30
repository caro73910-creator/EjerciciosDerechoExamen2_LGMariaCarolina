import java.util.Scanner;
public class Ejercicio16_Tienda {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 3 filas (artículos), 3 columnas (Nombre, Talla, Color)
        String[][] inventario = new String[3][3]; 
        for (int i = 0; i < 3; i++) {
		System.out.println("Artículo " + (i+1));
            	System.out.print("Nombre (ej. Camisa): ");
            	inventario[i][0] = scanner.next();
            	System.out.print("Talla: ");
            	inventario[i][1] = scanner.next();
            	System.out.print("Color: ");
            	inventario[i][2] = scanner.next();
        }
        System.out.println("\n--- INVENTARIO ---");
        System.out.printf("%-10s %-10s %-10s\n", "Articulo", "Talla", "Color");
        for (int i = 0; i < 3; i++) {
		System.out.printf("%-10s %-10s %-10s\n", inventario[i][0], inventario[i][1], inventario[i][2]);
		}
	}
}