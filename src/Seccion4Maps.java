import java.util.*;

public class Seccion4Maps {
    public static void main(String[] args) {
        // Ejercicio 4.1: Manejo de HashMap [cite: 27]
        Map<Integer, String> usuarios = new HashMap<>();
        usuarios.put(101, "Juan");
        usuarios.put(102, "Maria"); // put() para agregar [cite: 28]

        String nombre = usuarios.get(101); // Recuperar por clave [cite: 29]
        usuarios.replace(102, "Maria Jose"); // Actualizar existente [cite: 29]
        usuarios.remove(101); // Eliminar registro [cite: 30]

        // Ejercicio 4.2: Ordenamiento con TreeMap [cite: 31]
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(50, "Cincuenta");
        treeMap.put(10, "Diez");
        treeMap.put(30, "Treinta");

        for (Integer clave : treeMap.keySet()) { // Recorrer claves [cite: 32]
            System.out.println("Clave: " + clave + " - Valor: " + treeMap.get(clave));
        }
        // TreeMap ordena automáticamente por el orden natural de las claves[cite: 33].
    }
}