import java.util.*;

// Ejercicio 5.1: Orden natural con Comparable [cite: 36]
class Empleado implements Comparable<Empleado> {
    String nombre;
    int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public int compareTo(Empleado otro) {
        return Integer.compare(this.edad, otro.edad); // Orden por edad [cite: 37]
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}

// Ejercicio 5.2: Orden personalizado con Comparator [cite: 39]
class ComparadorNombre implements Comparator<Empleado> {
    @Override
    public int compare(Empleado e1, Empleado e2) {
        return e1.nombre.compareTo(e2.nombre); // Orden alfabético por nombre [cite: 40]
    }
}

public class Seccion5Ordenamiento {
    public static void main(String[] args) {
        List<Empleado> lista = new ArrayList<>();
        lista.add(new Empleado("Pedro", 40));
        lista.add(new Empleado("Ana", 25));
        lista.add(new Empleado("Luis", 30));

        // Orden natural (Edad)
        Collections.sort(lista); // Usa compareTo [cite: 38]
        System.out.println("Por edad: " + lista);

        // Orden personalizado (Nombre)
        Collections.sort(lista, new ComparadorNombre()); // Usa Comparator [cite: 41]
        System.out.println("Por nombre: " + lista);
    }
}