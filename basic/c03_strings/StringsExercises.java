package basic.c03_strings;

/*
Clase 34 - Ejercicios: Strings
Vídeo: https://youtu.be/JOAqpdM36wI?t=9838
*/

public class StringsExercises {

    public static void main(String[] args) {

        // 1. Concatena dos cadenas de texto.

        /*
        * Pseudocódigo:
        * 1) Crear una variable llamada "name" usando el tipo de dato "String" y almacenarle el valor "Cristian"
        * 2) Crear una variable llamada "last_name" usando el tipo de dato "String" y almacenarle el valor "Salazar"
        * 3) Crear una variable llamada "age" usando el tipo de dato "int" y almacenarle el valor "24"
        * 4) Crear una variable llamada "country" usando el tipo de dato "String" y almacenarle el valor "Colombia"
        * 5) Usar el metodo "System.out.println();" y concatenar todas las variables en la misma cadena de texto.
        * */

        System.out.println("--Exercise #1--");
        String name = "Cristian";
        String lastName = "Salazar";
        int age = 24;
        String country = "Colombia";
        System.out.println("Hi, my name is " + name + " " + lastName + ". I am " + age + " years old and I am from " + country + ".\n");

        // 2. Muestra la longitud de una cadena de texto.

        /*
        * Pseudocódigo:
        * 1) Crear una variable llamada "tongue_twister" usando la palabra reservada "var" y almacenarle el valor "Tres tristes tigres tragaban trigo en un trigal"
        * 2) Usar el metodo "System.out.println();" y mostrar en la terminal la cadena de texto que queremos comprobar su longitud.
        * 3) Usar nuevamente el metodo "System.out.println();" y mostrar en la terminal la longitud de la cadena de texto
        * */

        System.out.println("--Exercise #2--");
        var tongueTwister = "Tres tristes tigres tragaban trigo en un trigal";
        System.out.println("We're going to find out the length of the following Spanish tongue twister: " + tongueTwister + ".");
        System.out.println("The length of the tongue twister is: " + tongueTwister.length() + ".\n");

        // 3. Muestra el primer y último carácter de un string.

        /*
        * Pseudocódigo:
        * 1) Crear una variable llamada "word" usando el tipo de dato "String" y almacenarle el valor "Computer"
        * 2) Usar el metodo "System.out.println();" y el metodo "charAt()" para mostrar en la terminal el primer carácter de la cadena de texto
        * 3) Usar el metodo "System.out.println();", el metodo "length()" y el metodo "charAt();" para mostrar el último carácter de la cadena de texto
        * */

        System.out.println("--Exercise #3--");
        String word = "Computer";
        System.out.println("The first and last characters of the word '" + word + "' are:");
        System.out.println("First character: " + word.charAt(0) + ".");
        System.out.println("Last character: " + word.charAt(word.length() - 1) + ".\n");

        // 4. Convierte a mayúsculas y minúsculas un string.

        /*
        * Pseudocódigo:
        * 1) Crear una variable llamada "occupation" usando la palabra reservada "var" y almacenarle el valor "Software Engineer"
        * 2) Crear una variable llamada "toUpperCase" usando la palabra reservada "var" y al almacenarle la cadena de texto "Software Engineer" en mayúsculas
        * 3) Crear una variable llamada "toLowerCase" usando la palabra reservada "var" y almacenarle la cadena de texto "Software Engineer" en minúsculas
        * 4) Imprimir la variable llamada "toUpperCase"
        * 5) Imprimir la variable llamada "toLowerCase"
        * */

        System.out.println("--Exercise #4--");
        var occupation = "Software Engineer";
        var toUpperCase = occupation.toUpperCase();
        var toLowerCase = occupation.toLowerCase();
        System.out.println("Word '" + occupation + "':");
        System.out.println("Using the method toUpperCase(): " + toUpperCase + ".");
        System.out.println("Using the method toLowerCase(): " + toLowerCase + ".\n");

        // 5. Comprueba si una cadena de texto contiene una palabra concreta.

        /*
        * Pseudocódigo:
        * 1) Crear una variable llamada "sentence" usando el tipo de dato "var" y almacenarle el valor "We'll go to the park tomorrow morning"
        * 2) Crear una variable llamada "contains" usando el tipo de dato "boolean" y almacenarle el valor del resultado al usar el metodo "contains();" con la palabra "tomorrow"
        * 3) Imprimir en consola el resultado
        * */

        System.out.println("--Exercise #5--");
        var sentence = "We'll go to the park tomorrow morning";
        boolean contains = sentence.contains("tomorrow");
        System.out.println("Does the sentence 'We'll go to the park tomorrow morning' contain the word 'tomorrow'?");
        System.out.println("Using the method contains(): " + contains + ".\n");

        // 6. Formatea un string con un entero.

        /*
        * Pseudocódigo:
        * 1) Crear una variable llamada "city" usando el tipo de dato "String" y almacenarle el valor "Manizales"
        * 2) Crear una variable llamada "favoriteNumber" usando el tipo de dato "int" y almacenarle el valor "18"
        * 3) Crear una variable llamada "height" usando el tipo de dato "double" y almacenarle el valor "1.77"
        * 4) Imprimir en consola una cadena de texto usando el metodo "format();" y las 3 variables previamente declaradas e inicializadas
        * */

        System.out.println("--Exercise #6--");
        String city = "Manizales";
        int favoriteNumber = 18;
        double heigth = 1.77;
        System.out.println(String.format("Hi, my name is %s %s and I'm from %s, %s. I am %f meters tall and my favorite number is %d.\n", name, lastName, city, country, heigth, favoriteNumber));

        // 7. Elimina los espacios en blanco al principio y final de un string.

        /*
        * Pseudocódigo:
        * 1) Crear una variable llamada "trim" usando el tipo de dato "var" que almacene el valor "We are the champions" con muchos espacios al inicio y al final de la cadena de texto
        * 2) Imprimir en consola la variable "trim" quitándole los espacios al inicio y al final de la oración usando el metodo "trim();"
        * */

        System.out.println("--Exercise #7--");
        var trim = "   We are the champions     ";
        System.out.println("Sentence: '" + trim + "'");
        System.out.println("Using the method trim(): '" + trim.trim() + "'.\n");

        // 8. Sustituye todos los espacios en blanco de un string por un guión (-).

        /*
        * Pseudocódigo:
        * 1) Imprimir en consola el valor que contiene la variable "sentence" y explicar que cambiaremos todos los ' ' por '-'
        * 2) Imprimir nuevamente en consola el valor que contiene la variable "sentence" usando el metodo "replace();" cambiando todos los ' ' por '-'
        * */

        System.out.println("--Exercise #8--");
        System.out.println("We're going to replace each ' ' of the sentence '" + sentence + "' for '-'");
        System.out.println("Using the method replace(): " + sentence.replace(" ", "-") + ".\n");

        // 9. Comprueba si dos strings son iguales.

        /*
        * Pseudocódigo:
        * 1) Imprimir en consola las dos variables que pensamos usar. En este caso serán las variables "sentence" y "city"
        * 2) Usar el metodo "equals();" para comprobar si el contenido de ambas variables es el mismo e imprimirlo en pantalla
        * 3) Crear una variable llamada "name2" usando el tipo de dato "var" y almacenarle el valor "cristian"
        * 4) Usar el metodo "equalsIgnoreCase();" para comprobar si el contenido de las variables "name" y "name2" es el mismo e imprimir en consola
        * */

        System.out.println("--Exercise #9--");
        System.out.println("We are going to use the following sentences: '" + sentence + "' and '" + city +"'");
        System.out.println("Are both sentences the same? " + sentence.equals(city));
        var name2 = "cristian";
        System.out.println("We are also going to use the following words: '" + name + "' and '" + name2 + "'");
        System.out.println("Are both words the same? " + name.equalsIgnoreCase(name2) + ".\n");

        // 10. Comprueba si dos strings tienen la misma longitud.

        /*
        * Pseudocódigo:
        * 1) Imprimir en consola las dos variables que pensamos usar. En este caso serán las variables "sentence" y "city"
        * 2) Usar el metodo "length" en ambas variables para comprobar si tienen la misma longitud e imprimir el resultado en consola
        * */

        System.out.println("--Exercise #10--");
        System.out.println("We're going to use the following sentences: '" + sentence + "' and '" + city + "'");
        System.out.println(sentence + " length: " + sentence.length());
        System.out.println(city + " length: " + city.length());
        System.out.println("Do they have the same length? " + (sentence.length() == city.length()) + ".");
    }
}
