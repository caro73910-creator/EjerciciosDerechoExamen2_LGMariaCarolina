import java.util.Scanner;
public class Ejercicio4_Retiros{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		double saldo = 5000.00;
		String respuesta;
		do{
			System.out.println("Saldo disponible: $" + saldo);
			System.out.print("Monto a retirar:");
			double retiro=sc.nextDouble();
			if(retiro > saldo){
			System.out.println("Saldo insuficiente.");
			} else {
			saldo -= retiro;
			System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
			}
			System.out.println("Otra operacion (si/no): ");
			respuesta = sc.next();
			}
		while (respuesta.equalsIgnoreCase("Si"));
	}
} 
	