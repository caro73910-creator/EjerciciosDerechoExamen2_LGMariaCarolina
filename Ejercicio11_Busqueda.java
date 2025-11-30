import java.util.Scanner;
public class Ejercicio11_Busqueda{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int[] vector = new int[8];
		for (int i = 0; i<8; i++){
			System.out.print("Ingrese valor " + i + ": ");
			vector[i] = sc.nextInt();
		}
		System.out.print("Número a buscar: ");
        	int buscar = sc.nextInt();
        	boolean encontrado = false;

        	for (int num : vector) {
            		if (num == buscar) {
                		encontrado = true;
               		 break;
            		}
        	}
       		if (encontrado) 
		System.out.println("El número existe en el arreglo.");
        	else System.out.println("El número NO existe.");
    	}
}