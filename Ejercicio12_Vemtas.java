import java.util.Scanner;
	public class Ejercicio12_Vemtas{
		public static void main(String[]args){
			Scanner sc= new Scanner(System.in);
			double[] ventas = new double[7];
			String[] dias = { "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
			double total = 0, maxVenta = 0;
			int diaIndex = 0;
			for (int i=0; i<7; i++){
				System.out.print("Venta del dia " + dias[i] + ": $" );
				ventas[i] = sc.nextDouble();
				total += ventas[i];
				if (ventas[i] > maxVenta) {
					maxVenta = ventas[i];
					diaIndex = i;
				}
			}
			System.out.println("Venta Total: $" + total);
			System.out.println("Dia mayor de venta: " + dias[diaIndex] + " ($" + maxVenta + ")");
		}
	}