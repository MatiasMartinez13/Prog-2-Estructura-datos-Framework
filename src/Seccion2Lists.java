import java.util.*;

public class Seccion2Lists {
    public static void main(String[] args) {
        // Ejercicio 2.1: Operaciones CRUD en ArrayList [cite: 11]
        List<String> listaDinamica = new ArrayList<>();
        listaDinamica.add("Uno");
        listaDinamica.add("Dos");
        listaDinamica.add("Tres"); // Agregar elementos [cite: 12]

        listaDinamica.set(1, "Dos Actualizado"); // Actualiza el segundo [cite: 12]
        String primero = listaDinamica.get(0); // Recupera el primero [cite: 12]
        listaDinamica.remove(listaDinamica.size() - 1); // Elimina el último [cite: 12]

        // Ejercicio 2.2: Listas Inmutables vs LinkedList [cite: 13]
        List<String> inmutable = List.of("A", "B", "C"); // Lista inmutable [cite: 13]
        try {
            inmutable.add("D"); // Lanza UnsupportedOperationException [cite: 14]
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: No se puede modificar una lista inmutable.");
        }

        LinkedList<String> mutable = new LinkedList<>(inmutable); // De inmutable a mutable [cite: 15]
        mutable.add(1, "Nuevo elemento en medio"); // Inserción eficiente en el medio [cite: 15]
    }
}