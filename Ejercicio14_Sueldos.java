import java.util.Scanner;
public class Ejercicio14_Sueldos{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		String[] empleados = new String[4];
		double[][] sueldos = new double[4][3];
		double[] acumulado = new double[4];
		double totalEmpresa = 0, maxIngreso = -1;
		String mejorEmpleado ="";
	
		for (int i = 0; i < 4; i++) {
			System.out.print("Nombre empleado " + (i+1) + ": ");
			empleados[i] = sc.next();
			for (int j = 0; j < 3; j++) {
				System.out.print("Sueldo mes " + (j+1) + ": ");
				sueldos[i][j] = sc.nextDouble();
				acumulado[i] += sueldos[i][j];
			}
			totalEmpresa += acumulado[i];
			if (acumulado[i] > maxIngreso) {
				maxIngreso = acumulado[i];
				mejorEmpleado = empleados[i];
	    		}
		}
		System.out.println("Total pagado empresa: $" + totalEmpresa);
		System.out.println("Empleado con mayor ingreso: " + mejorEmpleado);
	}  
}   
