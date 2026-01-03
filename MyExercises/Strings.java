package MyExercises;

public class Strings {

    public static void main(String[] args) {

        // Declaración de cadenas de texto

        // Forma común
        String name = "Brais";
        // Otra forma, usando el constructor del objeto (no recomendable)
        var surname = new String("Moure");

        // Operaciones básicas

        // Concatenación
        System.out.println("--Concatenation--");
        System.out.println(name + " " + surname);

        // Longitud
        System.out.println("--Length--");
        System.out.println(name.length());

        // Obtener carácter
        System.out.println("--charAt--");
        System.out.println(name.charAt(4));
        // Otra forma de acceder al último índice del objeto name
        System.out.println(name.charAt(name.length() - 1));

        // Subcadena
        System.out.println("--Substring--");

        // Indicando solamente el índice inicial
        System.out.println(name.substring(2));

        // Indicando el índice inicial y el índice final
        System.out.println(name.substring(1, 3));

        // Mayúsculas y minúsculas
        System.out.println("--toUpperCase/toLowerCase--");
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        // Comprobar si contiene
        System.out.println("--Contains-");
        System.out.println("Hola, Java".contains("Brais")); // Retorna false
        System.out.println("Hola, Java".toUpperCase().contains("AVA")); // Hola, Java --> HOLA, JAVA --> Retorna true

        // == vs. equals
        var a = "Brais";
        var b = "Brais";
        var c = new String("Brais");
        var d = new String("BRAIS");
        System.out.println("--Equals--");
        System.out.println(a == b);
        System.out.println(a == c); // El '==' Compara las refencias de los objetos (retorna false)
        System.out.println(a.equals(c)); // Retorna true (.equals() es buena práctica)
        System.out.println(a.equalsIgnoreCase(c)); // Ignora las mayúsculas y minúsculas por eso da true

        // Trim
        System.out.println("--Trim--");
        System.out.println("   Hola, me llamo Brais   ".trim()); // Elimina espacios al inicio y al final

        // Replace
        System.out.println("--Replace--");
        System.out.println(" Hola, me llamo Brais ".replace(" ", "")); // Quitamos los espacios del String
        System.out.println(" Hola, me llamo Brais ".replace("Brais", "Cristian")); // Reemplazamos "Brais" por "Cristian"

        // Format
        var age = 37;
        System.out.println("--Format--");
        // %s & %d (marcadores de formato)
        System.out.println(String.format("Hola, me llamo %s. Tengo %d años.", name, age));
    }
}
