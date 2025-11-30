import java.util.Scanner;
	public class Ejercicio6_CalificacionesA{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		int aprobados = 0, reprobados = 0;
		double suma = 0;
 		for ( int i=1; i<=5; i++){
			System.out.print("Calificacion alumno "  + i + " (1 - 10):" );
			double cal=sc.nextDouble();
			suma = cal;
			if (cal >= 6 ) aprobados++;
			else reprobados++;
			}
			System.out.println("Aprobados:" + aprobados);
			System.out.println("Reprobados:" + reprobados);
			System.out.println("Promedio grupal:" + (suma/5));
	}
}