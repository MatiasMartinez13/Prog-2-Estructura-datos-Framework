import java.util.Arrays;

public class Seccion1Arrays {
    public static void main(String[] args) {
        // Ejercicio 1.1: Creación, actualización y recuperación [cite: 4]
        int[] numeros = new int[5]; // Tamaño de 5 elementos [cite: 4]
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50; // Asignación por índice [cite: 5]

        numeros[2] = 35; // Actualiza el tercer elemento [cite: 5]
        int ultimo = numeros[numeros.length - 1]; // Recupera el último usando length [cite: 5]
        System.out.println("Último elemento: " + ultimo);

        // Ejercicio 1.2: Ordenamiento y Búsqueda [cite: 6]
        String[] nombres = {"Zulema", "Carlos", "Ana", "Pedro"};
        Arrays.sort(nombres); // Orden ascendente [cite: 7]
        
        int posicion = Arrays.binarySearch(nombres, "Carlos"); // Búsqueda binaria [cite: 8]
        System.out.println("Posición de 'Carlos': " + posicion);
    }
}