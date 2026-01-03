package basic.c07_functions;
import java.util.ArrayList;
import java.util.Scanner;

/*
Clase 55 - Ejercicios: Funciones
Vídeo: https://youtu.be/JOAqpdM36wI?t=19521
*/


public class FunctionsExercises {

    public static void main(String[] args) {

        Scanner input = new Scanner (System.in);

        // 1. Crea una función que imprima "¡Te doy la bienvenida al curso de Java desde cero!".

        /*
        * Pseudocódigo:
        * 1. Declarar una función afuera de la función main encargada de imprimir por consola la frase: "¡Te doy la bienvenida al curso de Java desde cero!".
        * 2. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("--- Exercise #1 ---");
        welcomeMessage();

        // 2. Escribe una función que reciba un nombre como parámetro y salude a esa persona.

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese su nombre por consola y almacenarlo.
        * 2. Declarar una función afuera de la función main encargada de saludar a esa persona usando su respectivo nombre.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #2 ---");
        System.out.println("Insert your name:");
        String name = input.nextLine();
        personalizedMessage(name);

        // 3. Haz un metodo que reciba dos números enteros y devuelva su resta.

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese dos números enteros por consola y almacenarlos.
        * 2. Declarar una función afuera de la función main encargada de retornar la resta de esos dos números.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise # 3 ---");
        System.out.println("The following exercise returns the subtraction of two numbers!\nInsert the first integer number:");
        int num1 = input.nextInt();
        System.out.println("Insert the second integer number: ");
        int num2 = input.nextInt();
        System.out.println("The subtraction of " + num1 + "-" + num2 + " is: " + subtraction(num1, num2));

        // 4. Crea un metodo que calcule el cuadrado de un número (n * n).

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese un número por consola y almacenarlo.
        * 2. Declarar una función afuera de la función main encargada de retornar el cuadrado de ese número.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #4 ---");
        System.out.println("The following exercise calculates the square of any number!\nInsert an integer number:");
        int base = input.nextInt();
        System.out.println("The square of the integer number " + base + " is: " + square(base));

        // 5. Escribe una función que reciba un número y diga si es par o impar.

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese un número por consola y almacenarlo.
        * 2. Declarar una función afuera de la función main encargada de decir si un número es par o impar.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #5 ---");
        System.out.println("The following exercise checks if an integer number is even or odd!\nInsert an integer number:");
        int number = input.nextInt();
        evenOrOdd(number);

        // 6. Crea un metodo que reciba una edad y retorne true si es mayor de edad (y false en caso contrario).

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese su edad por consola y almacenarlo.
        * 2. Declarar una función afuera de la función main encargada de decir si una persona es mayor o menor de edad.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #6 ---");
        System.out.println("The following exercise checks if a person is a minor or an adult based on their age!\nInsert your age:");
        int age = input.nextInt();
        if(minorOrAdult(age)){
            System.out.println("You are an adult.");
        }
        else{
            System.out.println("You are a minor.");
        }
        input.nextLine();

        // 7. Implementa una función que reciba una cadena y retorne su longitud.

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese una palabra por consola y almacenarla.
        * 2. Declarar una función afuera de la función main encargada de retornar la longitud de esa cadena.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #7 ---");
        System.out.println("The following exercise returns the length of a String!\nInsert a String:");
        String string = input.nextLine();
        System.out.println("The length of the String " + string + " is: " + length(string));

        //  8. Crea un metodo que reciba un array de enteros, calcula su media y lo retorna.

        /*
        * Pseudocódigo:
        * 1. Declarar e inicializar un array de enteros.
        * 2. Declarar una función afuera de la función main encargada de recibir ese array de enteros y retornar la media.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #8 ---");
        System.out.println("The following exercise returns the arithmetic mean of an array: ");
        int[] array = {1,2,3,4,5,6,7,8,9,10};
        System.out.println("Arithmetic mean: " + arithmeticMean(array));

        // 9. Escribe un metodo que reciba un número y retorna su factorial.

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese un número por consola y almacenarlo.
        * 2. Declarar una función afuera de la función main encargada de recibir ese número y de retornar su factorial.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #9 ---");
        System.out.println("The following exercise returns the factorial of the integer number you insert!\nPlease, insert an integer number:");
        int num = input.nextInt();
        System.out.println("The factorial of the integer number " + num + " is: " + factorial(num));

        // 10. Crea una función que reciba un ArrayList<String> y lo recorra mostrando cada elemento.

        /*
        * Pseudocódigo:
        * 1. Declarar e inicializar un ArrayList que almacene cadenas de caracteres.
        * 2. Declarar una función afuera de la función main encargada de recibir ese ArrayList y de imprimir por consola cada elemento del mismo.
        * 3. Inicializar en la función main esa función previamente declarada.
        * */

        System.out.println("\n--- Exercise #10 ---");
        System.out.println("The following exercise shows the elements of an ArrayList!");
        ArrayList<String> arraylist = new ArrayList<>();
        arraylist.add("Isabella");
        arraylist.add("Cristian");
        arraylist.add("Juan");
        arraylist.add("Camilo");
        arraylist.add("Camila");
        arraylist.add("Pablo");
        printElements(arraylist);
    }

    // --- Exercise #1 ---
    public static void welcomeMessage(){
        System.out.println("Welcome to the Java from Scratch course!");
    }

    // --- Exercise #2 ---
    public static void personalizedMessage(String name){
        System.out.println("Hi, " + name + "!");
    }

    // --- Exercise #3 ---
    public static int subtraction(int num1, int num2){
        return (num1 - num2);
    }

    // --- Exercise #4 ---
    public static int square(int base){
        return (base*base);
    }

    // --- Exercise #5 ---
    public static void evenOrOdd(int number){
        if(number%2 == 0){
            System.out.println("The integer number " + number + " is an even number!");
        }
        else{
            System.out.println("The integer number " + number + " is an odd number!");
        }
    }

    // --- Exercise #6 ---
    public static boolean minorOrAdult(int age){
        if(age < 18){
            return false;
        }
        return true;
    }

    // --- Exercise #7 ---
    public static int length(String string){
        return string.length();
    }

    // --- Exercise #8 ---
    public static double arithmeticMean(int[] array){
        double total = 0;
        for(int integer:array){
            total += integer;
        }
        return total/(array.length);
    }

    // --- Exercise #9 ---
    public static int factorial(int num){
        int factorial = 1;
        for(int i=1; i<=num; i++){
            factorial *= i;
        }
        return factorial;
    }

    // --- Exercise #10 ---
    public static void printElements(ArrayList<String> arraylist){
        for(String element:arraylist){
            System.out.println(element);
        }
    }
}