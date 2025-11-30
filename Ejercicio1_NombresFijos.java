public class Ejercicio1_NombresFijos {
    public static void main(String[] args) {
        // Definimos los 10 nombres en un arreglo (vector)
        String[] nombres = {
            "Ana", "Luis", "María", "Carlos", "Sofía",
            "Jorge", "Lucía", "Pedro", "Fernanda", "Miguel"
        };

        int contador = 0; // Iniciamos el contador en 0 para leer el arreglo

        System.out.println("Lista de personas:");
        
        // Ciclo While para recorrer y mostrar los nombres
        while (contador < 10) {
            // Se imprime el nombre en la posición actual del contador
            System.out.println("Persona " + (contador + 1) + ": " + nombres[contador]);
            
            contador++; // Incrementamos para pasar al siguiente nombre
        }
    }
}