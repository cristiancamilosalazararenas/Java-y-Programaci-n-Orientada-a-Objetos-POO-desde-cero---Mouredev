package MyExercises;

import java.util.HashMap;
import java.util.HashSet;

public class Map {
    public static void main(String[] args) {

        // Declaración e inicialización
        HashMap<String, String> names = new HashMap<>();
        var numbers = new HashMap <Integer, String>();

        // Tamaño
        System.out.println(names.size());

        // Añadir elementos
        names.put("Brais", "brais@gmail.com");
        names.put("Moure", "moure@gmail.com");
        names.put("MoureDev", "mouredev@gmail.com");
        System.out.println(names.size());
        System.out.println(names);

        // Acceder a los elementos
        System.out.println(names.get("Moure"));
        System.out.println(names.get("Dev")); // Retorna "null"

        // Verificar elementos
        System.out.println(names.containsKey("Moure"));
        System.out.println(names.containsKey("Dev"));
        System.out.println(names.containsValue("moure@gmail.com"));

        // Eliminar elementos
        System.out.println(names.remove("Moure"));
        System.out.println(names.remove("MoureDev"));
        System.out.println(names);

        // Limpiar HashMap
        names.clear();
        System.out.println(names);

        // Modificación de elementos
        names.put("Brais", "brais@gmail.com");
        System.out.println(names);

        names.put("Brais", "braismouredev@gmail.com");
        System.out.println(names);

        names.replace("Moure", "mouredev@gmail.com"); // Reemplaza el valor si existe
        System.out.println(names);

        names.putIfAbsent("Moure", "mouredev@gmail.com"); // Inserta en el HashMap solo si la clave no existe
        System.out.println(names);

        // Otras operaciones
        System.out.println(names.isEmpty()); // Te dice si el HashMap está vacío
        System.out.println(names.values()); // Retorna una lista con los valores que tiene el HashMap
    }
}
