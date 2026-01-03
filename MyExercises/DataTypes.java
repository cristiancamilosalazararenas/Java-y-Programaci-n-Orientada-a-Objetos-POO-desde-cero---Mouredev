package MyExercises;

public class DataTypes {

    public static void main(String[] args) {

        // Tipos de datos primitivos

        // int: Representa números sin decimales
        int myInt = 37;
        System.out.println(myInt);

        // double: Representa números con decimales
        double myDouble = 1.77;
        System.out.println(myDouble);
        // Otros tipos de datos: float, long y byte

        // char: Representa solo un carácter y debemos usar ''
        char myChar = 'a';
        System.out.println(myChar);

        // boolean: Representa la lógica booleana (true o false)
        boolean myBoolean = true;
        myBoolean = false;
        System.out.println(myBoolean);

        // String: No es un dato primitivo, realmente hace referencia a una clase,
        // pero se usa mucho.
        String myString = "Hola, Java";
        System.out.println(myString);

        // Tipo de dato en tiempo de compilación
        // Solo se puede hacer con objetos de CLASES
        // Cada dato primitivo, tiene su respectiva clase en mayúscula
        System.out.println(myString.getClass().getSimpleName());
    }
}
