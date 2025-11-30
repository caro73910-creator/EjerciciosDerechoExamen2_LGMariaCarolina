import java.util.Scanner;

public class Ejercicio9_VectorCalif {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] calificaciones = new double[6];
        double suma = 0;

        for (int i = 0; i < 6; i++) {
            System.out.print("Calificación estudiante " + (i+1) + ": ");
            calificaciones[i] = scanner.nextDouble();
            suma += calificaciones[i];
        }

        System.out.println("--- Reporte ---");
        for (double c : calificaciones) System.out.print(c + " | ");
        System.out.println("\nPromedio general: " + (suma / 6));
    }
}