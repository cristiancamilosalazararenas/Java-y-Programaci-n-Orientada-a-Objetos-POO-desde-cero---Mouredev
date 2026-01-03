package basic.c05_structures;

/*
Clase 44 - Ejercicios: Estructuras
Vídeo: https://youtu.be/JOAqpdM36wI?t=15680
*/

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StructuresExercises {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Crea un Array con 5 valores e imprime su longitud.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un número entero y almacenarlo en una variable llamada "num1" usando el tipo de dato int.
        * 2) Solicitar al usuario que ingrese un segundo número entero y almacenarlo en una variable llamada "num2" usando el tipo de dato int.
        * 3) Solicitar al usuario que ingrese un tercer número entero y almacenarlo en una variable llamada "num3" usando el tipo de dato int.
        * 4) Solicitar al usuario que ingrese un cuarto número entero y almacenarlo en una variable llamada "num4" usando el tipo de dato int.
        * 5) Solicitar al usuario que ingrese un quinto número entero y almacenarlo en una variable llamada "num5" usando el tipo de dato int.
        * 6) Declarar e inicializar el Array almacenando en el mismo los 5 valores ingresados por el usuario.
        * 7) Usar la operación adecuada del Array para imprimir su longitud.
        * */

        System.out.println("--Exercise #1--");
        System.out.println("Enter the first integer: ");
        int num1 = input.nextInt();
        System.out.println("Enter the second integer: ");
        int num2 = input.nextInt();
        System.out.println("Enter the third integer: ");
        int num3 = input.nextInt();
        System.out.println("Enter the fourth integer: ");
        int num4 = input.nextInt();
        System.out.println("Enter the fifth integer: ");
        int num5 = input.nextInt();
        int [] numbers = new int [5];
        numbers[0] = num1;
        numbers[1] = num2;
        numbers[2] = num3;
        numbers[3] = num4;
        numbers[4] = num5;
        System.out.println("The numbers you entered into the array are: ");
        System.out.print("{");
        for (int i = 0; i<numbers.length; i++){
            System.out.print(" " + numbers[i] + " ");
        }
        System.out.println("}");
        System.out.println("The length of the array is: " + numbers.length + ".\n");

        // 2. Modifica uno de los valores del Array e imprime el valor del índice antes y después de modificarlo.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un índice para modificar el valor de algún elemento y almacenarlo en una variable llamada "index" usando el tipo de dato var
        * 2) Solicitar al usuario que ingrese un número para modificar el valor del índice deseado y almacenarlo en una variable llamada "newValue" usando el tipo de dato var
        * 3) Imprimir en consola el valor de ese índice antes de la modificación
        * 4) Imprimir en consola el valor de ese índice después de la modificación
        * */

        System.out.println("--Exercise #2--");
        System.out.println("Enter an index: ");
        var index = input.nextInt();
        System.out.println("Enter a new value for index " + index + ":");
        var newValue = input.nextInt();
        System.out.println("Array before being modified:");
        System.out.print("{");
        for (int i = 0; i<numbers.length; i++){
            System.out.print(" " + numbers[i] + " ");
        }
        System.out.println("}");
        numbers[index] = newValue;
        System.out.println("Array after being modified: ");
        System.out.print("{");
        for (int i = 0; i<numbers.length; i++){
            System.out.print(" " + numbers[i] + " ");
        }
        System.out.println("}\n");

        // 3. Crea un ArrayList vacío.

        /*
        * Pseudocódigo:
        * 1) Declarar e inicializar un ArrayList vacío
        * */

        System.out.println("--Exercise #3--");
        ArrayList <String> names = new ArrayList<>();

        // 4. Añade 4 valores al ArrayList y elimina uno a continuación.

        /*
         * Pseudocódigo:
         * 1) Solicitar al usuario que ingrese un primer nombre y almacenar el valor en el ArrayList
         * 2) Solicitar al usuario que ingrese un segundo nombre y almacenar el valor en el ArrayList
         * 3) Solicitar al usuario que ingrese un tercer nombre y almacenar el valor en el ArrayList
         * 4) Solicitar al usuario que ingrese un cuarto nombre y almacenar el valor en el ArrayList
         * 5) Mostrar en consola todos los nombres almacenados en el ArrayList
         * 6) Eliminar el último nombre del ArrayList
         * 7) Mostrar nuevamente por consola todos los nombres almacenados en el ArrayList
         */

        System.out.println("--Exercise #4--");
        System.out.println("Enter the first name: ");
        names.add(input.nextLine());
        System.out.println("Enter the second name: ");
        names.add(input.nextLine());
        System.out.println("Enter the third name: ");
        names.add(input.nextLine());
        System.out.println("Enter the fourth name: ");
        names.add(input.nextLine());
        System.out.println("The values you entered into the ArrayList are: ");
        System.out.print("{");
        for (int i = 0; i < names.size(); i++){
            System.out.print(" " + names.get(i) + " ");
        }
        System.out.println("}");
        System.out.println("After removing the last value '" + names.removeLast() + "' the values of the ArrayList are: ");
        System.out.print("{");
        for (int i = 0; i < names.size(); i ++){
            System.out.print(" " + names.get(i) + " ");
        }
        System.out.print("}\n");

        // 5. Crea un HashSet con 2 valores diferentes.
        /*
         * Pseudocódigo:
         * 1) Declarar e inicializar un HashSet que almacene tipos de dato "double"
         * 2) Solicitar al usuario que ingrese un número con decimales y almacenarlo en el HashSet
         * 3) Solicitar al usuario que ingrese un segundo número con decimales y almacenarlo en el HashSet
         */

        System.out.println("--Exercise #5--");
        HashSet<Double> decimals = new HashSet<>();
        System.out.println("Enter the first decimal value: ");
        decimals.add(input.nextDouble());
        System.out.println("Enter the second decimal value: ");
        decimals.add(input.nextDouble());
        System.out.println("The values you entered into the HashSet are: \n" + decimals + "\n"); // Los HashSet NO son ORDENADOS

        // 6. Añade un nuevo valor repetido y otro sin repetir al HashSet.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un nuevo valor repetido y almacenarlo en el Hashset
        * 2) Solicitar al usuario que ingrese un nuevo valor NO repetido y almacenarlo en el Hashset
        * 3) Mostrar en consola cómo quedó el Hashset
        * */

        System.out.println("--Exercise #6--");
        System.out.println("Enter a decimal value you entered before: ");
        decimals.add(input.nextDouble());
        System.out.println("Enter a new decimal value: ");
        decimals.add(input.nextDouble());
        System.out.println("The values that are into the HashSet are: \n" + decimals+ "\n");

        // 7. Elimina uno de los elementos del HashSet.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese un valor que desea eliminar del HashSet y almacenarlo en una variable llamada "remove" usando el tipo de dato "var"
        * 2) Mostrar en consola el HashSet antes de eliminar ese valor
        * 3) Mostrar en consola el HashSet después de eliminar ese valor
        * */

        System.out.println("--Exercise #7--");
        System.out.println("Enter a decimal value you want to remove from the HashSet: ");
        var remove = input.nextDouble();
        System.out.println("The HashSet looks like this before removing that element: \n" + decimals);
        decimals.remove(remove);
        System.out.println("The HashSet looks like this after removing that element: \n" + decimals + "\n");

        // 8. Crea un HashMap donde la clave sea un nombre y el valor el número de teléfono. Añade tres contactos.

        /*
        * Pseudocódigo:
        * 1) Declarar e inicializar un HashMap que almacene tanto para sus claves como para sus valores tipos de dato "String" llamada "contacts"
        * 2) Solicitar al usuario que ingrese 3 nombres, 3 números de teléfono y almacenarlos en el HashMap
        * 3) Mostrar en consola el HashMap después de añadirle los 3 contactos
        * */

        System.out.println("--Exercise #8--");
        HashMap <String, String> contacts = new HashMap<>();
        for (int i=0; i<3; i++){
            System.out.println("Enter a name: ");
            var name = input.nextLine();
            contacts.put(name, null);
            System.out.println("Enter a phone number: ");
            contacts.put(name, input.nextLine());
        }
        System.out.println("The HashMap looks like this after adding those 3 contacts: \n" + contacts + "\n");

        // 9. Modifica uno de los contactos y elimina otro.

        /*
        * Pseudocódigo:
        * 1) Solicitar al usuario que ingrese la clave del valor que desea modificar y almacenarlo en una variable llamada "key" usando el tipo de dato "String"
        * 2) Solicitar al usuario que ingrese el nuevo valor que quiere que almacene la clave
        * 3) Mostrar en consola el HashMap después de la modificación
        * 4) Solicitar al usuario que ingrese la clave del elemento que desea eliminar del HashMap
        * 5) Mostrar en consola el HashMap después de la eliminación de ese elemento
        * */

        System.out.println("--Exercise #9--");
        System.out.println("Enter a keyword to modify its value: ");
        String key = input.nextLine();
        System.out.println("Enter a value: ");
        contacts.put(key, input.nextLine());
        System.out.println("The HashMap looks like this after modifying the value of that element: \n" + contacts);
        System.out.println("Enter a keyword to remove that element: ");
        contacts.remove(input.nextLine());
        System.out.println("The HashMap looks like this after removing that element: \n" + contacts);

        // 10. Dado un Array, transfórmalo en un ArrayList, a continuación en un HashSet y finalmente en un HashMap con clave y valor iguales.

        /*
        * Pseudocódigo:
        * 1) Declarar e inicializar un Array
        * 2) Transformar el Array en un ArrayList
        * 3) Transformar el ArrayList en un HashSet
        * 4) Solicitar al usuario que ingrese un valor y transformar el HashSet en un HashMap con la misma clave y el mismo valor
        * 5) Mostrar en consola el HashMap
        * */

        System.out.println("--Exercise #10--");
        String[] toArray = {"Cristian"};
        ArrayList<String> toArrayList = new ArrayList<>(Arrays.asList(toArray));
        HashSet<String> toHashSet = new HashSet<>(toArrayList);
        System.out.print("Enter a value: ");
        String valueEntered = input.nextLine();
        toHashSet.add(valueEntered);
        HashMap<String, String> toHashMap = toHashSet.stream()
                .collect(Collectors.toMap(Function.identity(), value -> "Valor para " + value, (existing, replacement) -> existing, HashMap::new));
        System.out.println("HashSet: " + toHashSet);
        System.out.println("HashMap: " + toHashMap);

        input.close();
    }
}