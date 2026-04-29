import java.util.*;

public class Seccion3SetsDeque {
    public static void main(String[] args) {
        // Ejercicio 3.1: Unicidad en Sets [cite: 18]
        Set<Integer> conjunto = new HashSet<>();
        conjunto.add(10);
        conjunto.add(10);
        conjunto.add(10); // Intento de insertar el mismo número tres veces [cite: 19]

        System.out.println("Tamaño del Set (debe ser 1): " + conjunto.size()); // Verifica unicidad [cite: 19]
        System.out.println("¿Existe el 10?: " + conjunto.contains(10)); // Comprueba existencia [cite: 20]
        conjunto.remove(10); // Eliminar [cite: 20]
        
        // El orden no está garantizado en HashSet [cite: 21]

        // Ejercicio 3.2: Colas de doble extremo [cite: 22]
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.addFirst("Inicio"); // Agregar al inicio [cite: 23]
        deque.addLast("Final");   // Agregar al final [cite: 23]

        deque.removeFirst(); // Recupera y elimina del inicio [cite: 24]
        deque.removeLast();  // Recupera y elimina del final [cite: 24]
    }
}