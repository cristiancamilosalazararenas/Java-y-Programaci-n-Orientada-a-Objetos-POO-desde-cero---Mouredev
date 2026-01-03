package MyExercises;

public class Arrays {
    public static void main(String[] args) {
        // Conjunto de datos del mismo tipo indexados a nivel de secuencia

        // Declaración e inicialización
        int [] numbers = new int [3];
        System.out.println("--Dirección de Memoria array 'numbers'--");
        System.out.println(numbers); // Muestra en consola la dirección de memoria
        System.out.println("\n--Longitud--");
        System.out.println(numbers.length); // Muestra en consola la longitud del array

        // Otra forma de declarar e inicializar arrays
        String [] names = {"Brais", "Moure", "mouredev"};
        System.out.println("\n--Dirección de memoria array 'names'--");
        System.out.println(names); // Muestra en consola la dirección de memoria

        // Acceso
        System.out.println("\n--Acceso a datos del array 'names' y 'numbers'--");
        System.out.println(names[0]);
        System.out.println(numbers[0]); // Retorna 0 por defecto (no tiene almacenado algún valor)
        System.out.println((new String [3])[0]); // Retorna null por defecto (no tiene almacenado algún valor)

        // Modificación
        System.out.println("\n--Modificación de arreglos--");
        numbers[0] = 1;
        numbers[1] = 10;
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        // numbers[3] = 2; Error
        System.out.println(names[2]);
        names[2] = "mouredev@gmail.com";
        System.out.println(names[2]);
        names[2] = null;
        System.out.println(names[2]);
        //numbers[2] = null; Error
        boolean [] booleans = new boolean[5];
        System.out.println(booleans [4]); // Retorna false por defecto
    }
}

