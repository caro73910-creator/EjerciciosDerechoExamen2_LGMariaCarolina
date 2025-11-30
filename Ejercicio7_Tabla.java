import java.util.Scanner;
public class Ejercicio7_Tabla{
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Ingrese un numero entero:");
	int num = sc.nextInt();
	for (int i = 1; i<=10; i++){
		System.out.println(num + " x " + i + "=" + (num * i));
		}
	}
}	