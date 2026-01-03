package MyExercises;

import java.util.ArrayList;

public class List {
    public static void main(String[] args) {

        // Declaración e inicialización (Forma clásica)
        ArrayList <String> names = new ArrayList <>();
        // Declaración e inicialización (Forma moderna)
        var numbers = new ArrayList<Integer>(); // No puede ser 'int', debe ser 'Integer'

        // Tamaño
        System.out.println("--Tamaño ArrayList 'names'--");
        System.out.println(names.size());

        // Añadir elementos
        System.out.println("\n--Añadir elementos ArrayList 'names'--");
        names.add("Brais");
        names.add("Moure");
        names.add("MoureDev");
        System.out.println(names.size());

        // Acceder a los elementos
        System.out.println("\n--Acceder a los elementos--");
        System.out.println(names.get(0));
        System.out.println(names.getFirst()); // Otra forma de acceder al primer elemento
        System.out.println(names.get(1));
        System.out.println(names.getLast()); // Otra forma de acceder al último elemento

        // Modificar los elementos
        System.out.println("\n--Modificar los elementos--");
        names.set(2, "mouredev@gmail.com");
        System.out.println(names.get(2));

        // Eliminar elementos
        System.out.println("\n--Eliminar elementos--");
        names.remove(2);
        // System.out.println(names.get(2)); Error
        System.out.println(names.size());

        // Buscar elementos
        System.out.println("\n--Buscar elementos--");
        System.out.println(names.contains("Brais")); // Retornan 'true' o 'false'
        System.out.println(names.contains("mouredev@gmail.com"));

        // Limpiar ArrayList
        System.out.println("\n--Limpiar ArrayList--");
        names.clear();
        System.out.println(names.size());
    }
}