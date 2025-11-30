import java.util.Scanner;
	public class Ejercicio10_Inverso{
		public static void main(String[]args){
			Scanner sc=new Scanner(System.in);
			int[] num = new int[10];
			for (int i = 0; i<10; i++){
				System.out.print("Numero " + i + ": ");
				num[i] = sc.nextInt();
			}
			System.out.println("Orden inverso:");
        		for (int i = 9; i >= 0; i--) {
           			 System.out.print(num[i] + " ");
        		}
        		System.out.println();
    	}
}