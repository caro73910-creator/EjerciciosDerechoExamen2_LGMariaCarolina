public class Ejercicio8_Ahorro{
	public static void main(String[]args){
		double ahorro = 0;
		for (int mes = 1; mes<=12; mes++){
			ahorro += 500;
			ahorro += ahorro * 0.09;
			System.out.printf("Mes %d: $%.2f\n", mes, ahorro);
		}
		System.out.printf("Total final: $%.2f\n", ahorro);
	}
}