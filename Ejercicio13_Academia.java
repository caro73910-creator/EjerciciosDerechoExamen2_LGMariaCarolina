import java.util.Scanner;

public class Ejercicio13_Academia {
	public static void main(String[] args) {
        	Scanner scanner = new Scanner(System.in);
        	// 3 filas (Niveles), 4 columnas (Idiomas)
        	int[][] academia = new int[3][4]; 

        	System.out.println("Ingrese datos de 12 estudiantes:");
        	for (int i = 1; i <= 12; i++) {
            		System.out.println("Estudiante " + i + ":");
            		System.out.println("Nivel (0 = Básico, 1 = Medio, 2 = Perfecto): ");
            		int nivel = scanner.nextInt();
            		System.out.println("Idioma (0 = Ingles, 1 = Frances, 2 = Aleman, 3 = Ruso): ");
            		int idioma = scanner.nextInt();

            		if (nivel >= 0 && nivel < 3 && idioma >= 0 && idioma < 4) {
               	 	academia[nivel][idioma]++; // Incrementa contador en esa celda
           		}
        	}

        	System.out.println("\n------ Matriz de Alumnos ------");
        	System.out.println("\tIng\tFran\tAle\tRus");
        	String[] niveles = {"Básico", "Medio ", "Perfec"};
        
        	for (int i = 0; i < 3; i++) {
            		System.out.print(niveles[i] + "\t");
            		for (int j = 0; j < 4; j++) {
                		System.out.print(academia[i][j] + "\t");
            		}
            		System.out.println();
   	     	}
   	 }
}