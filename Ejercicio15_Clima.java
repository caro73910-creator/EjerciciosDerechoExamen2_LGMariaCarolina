import java.util.Scanner;
public class Ejercicio15_Clima{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	String[] paises = new String[4];
	double[][] temp = new double[4][3];
	double maxMedia = -100;
	String paisMasCal = "";
	for (int i=0; i<4; i++){
		System.out.print("Pais " + (i+1) + ": ");
		paises[i] = sc.next();
		double suma = 0;
 		for (int j=0; j<3; j++){
			System.out.print("Temp. mes" + (j+1) + ": ");
			temp[i][j] = sc.nextDouble();
			suma += temp[i][j];
		}
		double media = suma / 3;
            	System.out.printf("Media trimestral de %s: %.2f\n", paises[i], media);
            	if (media > maxMedia) {
    			maxMedia = media;
    			paisMasCal = paises[i];
            	}
	}
        System.out.println("País con mayor temperatura media: " + paisMasCal);
    }
}
