import java.util.Scanner;
public class Ejercicio17_AtletasSimple {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Definir cantidad de atletas y la matriz
        System.out.print("¿Cuántos atletas deseas registrar? ");
        int n = scanner.nextInt();

        // Matriz de String: Filas = atletas, Columnas = 4 (Nombre, Apellido, Especialidad, Tiempo)
        String[][] atletas = new String[n][4]; 

        // 2. Ciclo para ingreso de datos
        System.out.println("\n--- REGISTRO DE ATLETAS ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Atleta " + (i + 1) + ":");
            System.out.print("Nombre: ");
            atletas[i][0] = scanner.next();
            System.out.print("Apellido: ");
            atletas[i][1] = scanner.next();
            System.out.print("Especialidad: ");
            atletas[i][2] = scanner.next();
            System.out.print("Tiempo (s): ");
            atletas[i][3] = scanner.next(); // Se guarda como texto
            System.out.println("---");
        }

        // 3. Mostrar Tabla y buscar al ganador
        double mejorTiempo = Double.MAX_VALUE; // Inicializamos con un número muy grande
        int indiceGanador = -1;

        System.out.println("\n--- TABLA DE RESULTADOS ---");
        // Encabezados alineados a la izquierda
        System.out.printf("%-10s %-10s %-15s %-10s\n", "NOMBRE", "APELLIDO", "ESPECIALIDAD", "TIEMPO");
        System.out.println("---------------------------------------------------");

        for (int i = 0; i < n; i++) {
            // Imprimimos la fila con formato: %-10s reserva 10 espacios de texto
            System.out.printf("%-10s %-10s %-15s %-10s\n", 
                              atletas[i][0], atletas[i][1], atletas[i][2], atletas[i][3]);

            // Convertimos el texto a número directamente
            double tiempoActual = Double.parseDouble(atletas[i][3]);

            // Comparamos para ver si es el nuevo record
            if (tiempoActual < mejorTiempo) {
                mejorTiempo = tiempoActual;
                indiceGanador = i;
            }
        }
        System.out.println("---------------------------------------------------");

        // 4. Resultado final
        if (indiceGanador != -1) {
            System.out.println("\n*** MEJOR TIEMPO ***");
            System.out.println("Atleta: " + atletas[indiceGanador][0] + " " + atletas[indiceGanador][1]);
            System.out.println("Tiempo: " + mejorTiempo + " segundos.");
        }
    }
}