package basic.c04_conditionals;
import java.util.Scanner; // Importamos la clase Scanner

/*
Clase 38 - Ejercicios: Condicionales
Vídeo: https://youtu.be/JOAqpdM36wI?t=11021
*/

public class ConditionalsExercises {

    public static void main(String[] args) {

        // Creamos una instancia de la clase Scanner
        Scanner input = new Scanner (System.in);

        // 1. Establece la edad de un usuario y muestra si puede votar (mayor o igual a 18).
        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese su edad por consola.
        * 2) Almacenar el resultado en una variable llamada "age" usando el tipo de dato "var"
        * 3) Usar la palabra reservada "if" que imprima en pantalla "You are of legal age to vote"
        * 4) Usar la palabra reservada "else" que imprima en pantalla "You are NOT of legal age to vote"
        * */

        System.out.println("--Exercise #1--");
        System.out.println("How old are you?");
        var age = input.nextInt();
        if (age >= 18){
            System.out.println("You are allowed to vote.\n");
        }
        else{
            System.out.println("You are not old enough to vote.\n");
        }

        // 2. Declara dos números y muestra cuál es mayor, o si son iguales.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un número por consola
        * 2) Almacenar el resultado en una variable llamada "num1" usando el tipo de dato "int"
        * 3) Solicitar nuevamente al usuario que ingrese un número por consola
        * 4) Almacenar el resultado en una variable llamada "num2" usando el tipo de dato "var"
        * 5) Usar las palabras reservadas "if", "else if" y "else" para mostrar en consola cuál número es el mayor o si son iguales
        * */

        System.out.println("--Exercise #2--");
        System.out.println("Type in a number: ");
        int num1 = input.nextInt();
        System.out.println("Type in another number: ");
        var num2 = input.nextInt();
        if (num1 > num2){
            System.out.println(num1 + " is greater than " + num2 + ".\n");
        }
        else if(num2 > num1){
            System.out.println(num2 + " is greater than " + num1 + ".\n");
        }
        else{
            System.out.println(num1 + " and " + num2 + " are the same number.\n");
        }

        // 3. Dado un número, verifica si es positivo, negativo o cero.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un número por consola
        * 2) Almacenar el resultado en una variable llamada "num3" usando el tipo de dato "int"
        * 3) Usar las palabras reservadas "if", "else if" y "else" para saber si el número ingresado es positivo, negativo o cero
        * */

        System.out.println("--Exercise #3--");
        System.out.println("Type in a number: ");
        int num3 = input.nextInt();
        if (num3 > 0){
            System.out.println("The number you typed in is positive.\n");
        }
        else if (num3 < 0){
            System.out.println("The number you typed in is negative.\n");
        }
        else {
            System.out.println("The number you typed in is 0.\n");
        }

        // 4. Crea un programa que diga si un número es par o impar.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un número.
        * 2) Almacenar el resultado en una variable llamada "num4" usando el tipo de dato "var"
        * 3) Usar el operador aritmético "%" junto a la palabra reservada "if" para verificar si el número es par
        * 4) Usar la palabra reservada "else" para aquellos casos en que el número ingresado sea impar
        * */

        System.out.println("--Exercise #4--");
        System.out.println("Type in a number: ");
        var num4 = input.nextInt();
        if (num4 % 2 == 0){
            System.out.println("The number you typed in is an even number.\n");
        }
        else{
            System.out.println("The number you typed in is an odd number.\n");
        }

        // 5. Verifica si un número está en el rango de 1 a 100.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un número decimal
        * 2) Almacenar el resultado en una variable llamada "num5" usando el tipo de dato "double"
        * 3) Usar la palabra reservada "if", los operadores comparativos ">=" y "<=" y el operador lógico "&&". Mostrar el resultado en consola
        * 4) Usar la palabra reservada "else" y mostrar en consola que el número no se encuentra dentro de ese rango
        * */

        System.out.println("--Exercise #5--");
        System.out.println("Type in a decimal number: ");
        double num5 = input.nextDouble();
        if (num5 >= 1 && num5 <=100){
            System.out.println("The number you typed in is between 1 and 100.\n");
        }
        else{
            System.out.println("The number you typed in is either below 1 or above 100.\n");
        }

        // 6. Declara una variable con el día de la semana (1-7) y muestra su nombre con switch.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un número del 1 al 7
        * 2) Almacenar el resultado en una variable llamada "day" usando el tipo de dato "var"
        * 3) Usar la palabra reservada "switch" y su debida estructura para mostrar en pantalla el día de la semana escrito por el usuario
        * 4) En caso de que el usuario ingrese un número no válido, mostrar en consola "error"
        * */

        System.out.println("--Exercise #6--");
        System.out.println("Type in a number: ");
        var day = input.nextInt();
        switch (day){
            case 1:
                System.out.println("Monday.\n");
                break;
            case 2:
                System.out.println("Tuesday.\n");
                break;
            case 3:
                System.out.println("Wednesday.\n");
                break;
            case 4:
                System.out.println("Thursday.\n");
                break;
            case 5:
                System.out.println("Friday.\n");
                break;
            case 6:
                System.out.println("Saturday.\n");
                break;
            case 7:
                System.out.println("Sunday.\n");
                break;
            default:
                System.out.println("Please enter a valid option.\n");
        }

        // 7. Simula un sistema de notas: muestra "Sobresaliente", "Aprobado" o "Suspenso" según la nota (0-100).

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese su nota
        * 2) Almacenar el resultado en una variable llamada "grade" usando el tipo de dato "int"
        * 3) Usar las palabras reservadas "if", "else if" y "else" junto al operador lógico "&&" y los operadores comparativos.
        * 4) Imprimir en consola el resultado de la nota.
        * */

        System.out.println("--Exercise #7--");
        System.out.println("Enter your grade: ");
        int grade = input.nextInt();
        if(grade >= 0 && grade < 50){
            System.out.println("You failed the test.\n");
        }
        else if(grade >= 50 && grade < 80){
            System.out.println("You passed the test.\n");
        }
        else{
            System.out.println("You got an outstanding grade.\n");
        }

        // 8. Escribe un programa que determine si puedes entrar al cine: debes tener al menos 15 años o ir acompañado.

        /*
        * Pseudocódigo
        * 1) Solicitar al usuario que ingrese su edad
        * 2) Almacenar el resultado en la variable llamada "age"
        * 3) Solicitar al usuario que ingrese si se encuentra acompañado
        * 4) Almacenar el resultado en una variable llamada "acompañado" usando el tipo de dato "int"
        * 5) Usar las palabras reservadas "if", "else if" y "else" para las 2 posibles situaciones a las que nos podemos enfrentar
        * 6) Mostrar en consola si el usuario puede ingresar al cine
        * */

        System.out.println("--Exercise #8--");
        System.out.println("Enter your age: ");
        age = input.nextInt();
        System.out.println("Enter '1' if you are accompanied, otherwise enter '0':");
        int accompanied = input.nextInt();
        if (age >= 15 || accompanied == 1){
            System.out.println("You’re allowed to enter the cinema.\n");
        }
        else{
            System.out.println("You're not allowed to enter the cinema.\n");
        }

        // 9. Crea un programa que diga si una letra es vocal o consonante.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un carácter
        * 2) Almacenar el valor en una variable llamada "character" usando el tipo de dato "String"
        * 3) Usar la palabra reservada "if" y almacenar en la condición a evaluar todas las vocales e imprimir en consola si el carácter almacenado es una vocal
        * 4) Usar la palabra reservada "else" e imprimir en consola si el carácter almacenado es una consonante
        * */

        System.out.println("--Exercise #9--");
        System.out.println("Enter a character: ");
        String character = input.next();
        if (character.equals("a") || character.equals("e") || character.equals("i") || character.equals("o") || character.equals("u")){
            System.out.println("The character you entered was a vowel.\n");
        }
        else{
            System.out.println("The character you entered was a consonant.\n");
        }

        // 10. Usa tres variables a, b, c y muestra cuál es el mayor de las tres.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un número
        * 2) Almacenar el valor en una variable llamada "a" usando el tipo de dato "var"
        * 3) Solicitar al usuario que ingrese otro número
        * 4) Almacenar el valor en una variable llamada "b" usando el tipo de dato "var"
        * 5) Solicitar al usuario que ingrese un último número
        * 6) Almacenar el valor en una variable llamada "c" usando el tipo de dato "var"
        * 7) Usar las palabras reservadas relacionadas con los condicionales "if", "else if" y "else" para mostrar por consola el valor mayor
        * */

        System.out.println("--Exercise #10--");
        System.out.println("Enter a number: ");
        var a = input.nextInt();
        System.out.println("Enter another number: ");
        var b = input.nextInt();
        System.out.println("Enter the last number: ");
        var c = input.nextInt();
        if (a > b && a > c){
            System.out.println("The number " + a + " is the greatest number.\n");
        }
        else if(b > a && b > c){
            System.out.println("The number " + b + " is the greatest number.\n");
        }
        else{
            System.out.println("The number " + c + " is the greatest number.\n");
        }

        // Cerramos la instancia de la clase Scanner (buena práctica)
        input.close();
    }
}
