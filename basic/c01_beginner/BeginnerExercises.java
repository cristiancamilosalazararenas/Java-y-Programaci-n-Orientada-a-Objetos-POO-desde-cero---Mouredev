package basic.c01_beginner;

/*
Clase 17 - Ejercicios: Variables y constantes
Vídeo: https://youtu.be/JOAqpdM36wI?t=6732
*/

public class BeginnerExercises {

    public static void main(String[] args) {

        // 1. Declara una variable de tipo String y asígnale tu nombre.
        String name = "Cristian Camilo Salazar";
        System.out.println("My name is: " + name + ".");

        // 2. Crea una variable de tipo int y asígnale tu edad.
        int age = 24;
        System.out.println("I am " + age + " years old.");

        // 3. Crea una variable double con tu altura en metros.
        double height = 1.76;
        System.out.println("I am " + height + " tall.");

        // 4. Declara una variable de tipo boolean que indique si te gusta programar.
        boolean likeProgramming = true;
        System.out.println("Do I like programming? " + likeProgramming + ".");

        // 5. Declara una constante con tu email.
        final String email = "cristianc.salazara@autonoma.edu.co";
        System.out.println("My email address is: " + email + ".");

        // 6. Crea una variable de tipo char y guárdale tu inicial.
        char initial = 'C';
        System.out.println("My initial is: " + initial + ".");

        // 7. Declara una variable de tipo String con tu localidad, y a continuación cambia su valor y vuelve a imprimirla.
        /*
        1) Declaramos una variable de tipo String con el nombre location y le asignamos el valor Manizales
        2) Imprimo el valor
        3) Cambio el valor de la variable con Pereira
        4) Imprimo el nuevo valor
        */
        String location = "Manizales";
        System.out.println("My location is: " + location + ".");
        location = "Pereira";
        System.out.println("I actually live in: " + location + ".");

        // 8. Crea una variable int llamada a, otra b, e imprime la suma de ambas.
        /*
        * 1) Crear una variable int llamada a con un valor aleatorio
        * 2) Crear una variable int llamada b con un valor aleatorio
        * 3) Sumar ambas variables y almacenarlas en otra variable
        * 4) Imprimir el resultado
        */

        int a = 7;
        int b = 100;
        int answer;
        answer = a + b;
        System.out.println("The answer is: " + answer + ".");

        // 9. Imprime el tipo de dos variables creadas anteriormente.
        /*
        * 1) Imprimir el tipo de la variable location
        * 2) Imprimir el tipo de la constante email
        * */

        System.out.println(location.getClass().getSimpleName());
        System.out.println(email.getClass().getSimpleName());

        // 10. Intenta declarar una variable sin inicializarla y luego asígnale un valor antes de imprimirla.

        char character;
        character = 'I';
        System.out.println("The character is: " + character + ".");
    }
}
