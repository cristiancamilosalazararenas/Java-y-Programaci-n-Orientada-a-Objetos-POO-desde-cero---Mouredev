package MyExercises;

import java.util.HashSet;

public class Set {
    public static void main(String[] args) {

        // Declaración e inicialización
        HashSet<String> names = new HashSet<>();
        var numbers = new HashSet<Integer>();

        // Tamaño
        System.out.println("--Tamaño--");
        System.out.println(names.size() + "\n");

        // Añadir elementos
        System.out.println("--Añadir elementos--");
        names.add("Brais");
        names.add("Moure");
        names.add("MoureDev");
        names.add("mouredev@gmail.com");
        System.out.println(names.size());
        System.out.println(names + "\n"); // Se almacenan de forma ordenada

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

        // Eliminar elementos
        System.out.println("--Eliminar elementos--");
        names.remove("Brais");
        System.out.println(names.size() + "\n");

        // Buscar elementos
        System.out.println("--Buscar elementos--");
        System.out.println(names.contains("Brais")); // Retorna 'true'
        System.out.println(names.contains("mouredev@gmail.com") + "\n"); // Retorna 'false'

        // Conjuntos
        // names.addAll(numbers); Error (incompatibilidad de datos)
        System.out.println("--Conjuntos--");
        var countries = new HashSet<String>();
        countries.add("España");
        countries.add("México");
        countries.add("Argentina");
        countries.add("MoureDev");

        names.addAll(countries); // Añade a un HashSet todos los elementos de otro HashSet
        System.out.println(names);
        names.removeAll(countries);
        System.out.println(names);

        names.retainAll(countries);
        System.out.println(names);
    }
}