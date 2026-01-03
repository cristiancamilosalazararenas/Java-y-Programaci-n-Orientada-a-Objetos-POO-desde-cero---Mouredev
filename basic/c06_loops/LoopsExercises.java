package basic.c06_loops;
import java.util.*;

/*
Clase 50 - Ejercicios: Bucles
Vídeo: https://youtu.be/JOAqpdM36wI?t=17993
*/

public class LoopsExercises {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Imprime los números del 1 al 10 usando while.

        /*
        * Pseudocódigo:
        * 1. Declarar e inicializar una variable de tipo int llamada index con valor 0.
        * 2. Declarar un bucle while que contenga una condición en la que el index no puede ser mayor a 10.
        * 3. Usar el operador de incremento en la variable index dentro del bucle while.
        * 4. Imprimir en pantalla el valor de la variable index.
        * */

        System.out.println("--- Exercise #1 ---");
        int index = 0;
        while(index < 10){
            index++;
            System.out.println(index);
        }

        // 2. Usa do-while para mostrar todos los valores de un ArrayList.

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese por consola todos los valores que desee que tenga el ArrayList (Usando do-while).
        * 2. Añadir esos elementos a un ArrayList llamado values.
        * 3. Declarar nuevamente el valor de index a 0.
        * 4. Usar un do-while donde en el bloque de código primero se imprima el valor y después se incremente en 1 el valor de index.
        * 5. La condición del do-while debe ser hasta que el index sea igual al tamaño del ArrayList.
        * */

        System.out.println("\n--- Exercise #2 ---");
        ArrayList <Integer> values = new ArrayList<>();
        int option;
        do{
            System.out.println("Enter an integer value into the ArrayList: ");
            int integer = input.nextInt();
            values.add(integer);
            System.out.println("Do you want to enter another integer value?");
            System.out.println("Yes: 1 \nNo: 0");
            option = input.nextInt();
        }while(option == 1);
        index = 0;
        System.out.println("The values you entered into the ArrayList are:");
        do{
            System.out.println(values.get(index));
            index++;
        }while(index <= values.size() - 1);

        // 3. Imprime los múltiplos de 5 del 1 al 50 usando for.

        /*
        * Pseudocódigo:
        * 1. Declarar un bucle for(clásico) que tenga la siguiente condición: int i = 1; i <= 50; i++
        * 2. Dentro del bucle for colocar un condicional if con la siguiente condición: i % 5 == 0
        * 3. Si esa condición se cumple imprimir i.
        * */

        System.out.println("\n--- Exercise #3 ---");
        System.out.println("Multiples of 5:");
        for(int i = 1; i <= 50; i++){
            if(i % 5 == 0){
                System.out.println(i);
            }
        }

        // 4. Recorre un Array de 5 números e imprime la suma total.

        /*
        * Pseudocódigo:
        * 1. Declarar e inicializar un Array con 5 valores enteros.
        * 2. Declarar e inicializar una variable llamada "suma" de tipo int que inicie en 0.
        * 3. Declarar un for each que recorra toda la lista.
        * 4. Dentro del for each sumar todos los valores del Array.
        * 5. Mostrar por consola el resultado.
        * */

        System.out.println("\n--- Exercise #4 ---");
        int[] numbers = {10,20,30,40,50};
        int sum = 0;
        for(int number:numbers){
            sum += number;
        }
        System.out.println("The total is: " + sum);

        // 5. Usa un for para recorrer un Array y mostrar sus valores.

        /*
        * Pseudocódigo:
        * 1. Usar el array previamente declarado e inicializado.
        * 2. Declarar un for encargado de recorrer el Array.
        * 3. Dentro del for mostrar por consola el valor que se encuentra en ese índice
        * */

        System.out.println("\n--- Exercise #5 ---");
        System.out.println("The Array has the following values: ");
        for(int i=0; i<numbers.length; i++){
            System.out.println(numbers[i]);
        }

        // 6. Usa for-each para recorrer un HashSet y un HashMap.

        /*
        * Pseudocódigo:
        * 1. Declarar e inicializar un HashSet con los valores que desee.
        * 2. Declarar e inicializar un HashMap con los valores que desee.
        * 3. Declarar un for-each encargado de recorrer el HashSet y mostrar por pantalla los valores correspondientes.
        * 4. Declarar otro for-each encargado de recorrer el HashMap y mostrar por pantalla los valores correspondientes (No las claves).
        * */

        System.out.println("\n--- Exercise #6 ---");
        HashSet<String> hashset = new HashSet<>();
        hashset.add("Cristian");
        hashset.add("Camilo");
        hashset.add("Salazar");
        HashMap<Integer, String> hashmap = new HashMap<>();
        hashmap.put(0, "25 años");
        hashmap.put(1, "Ingeniería de sistemas");
        hashmap.put(2, "Colombia");
        System.out.println("The values the HashSet has are: ");
        for(String value:hashset){
            System.out.println(value);
        }
        System.out.println("The values the HashMap has are: ");
        for(Map.Entry<Integer, String> value:hashmap.entrySet()){
            System.out.println(value.getValue());
        }

        // 7. Imprime los números del 10 al 1 (descendiente) con un bucle for.

        /*
        * Pseudocódigo:
        * 1. Declarar un ciclo for en el que el índice inicie en 10 y vaya disminuyendo de uno en uno.
        * 2. Dentro del ciclo for, imprimir en pantalla el valor actual del índice.
        * */

        System.out.println("\n--- Exercise #7 ---");
        System.out.println("Values from 10 to 1 in descending order: ");
        for(int i=10; i>0; i--){
            System.out.println(i);
        }

        // 8. Usa continue para saltar los múltiplos de 3 del 1 al 20.

        /*
        * Pseudocódigo:
        * 1. Declarar un ciclo for que inicie en 1 y termine en 20.
        * 2. Dentro del ciclo for crear una condición (if) en el que evalue si el índice es multiplo de 3. Si lo es, continue, de resto, imprimir en consola.
        * */

        System.out.println("\n--- Exercise #8 ---");
        System.out.println("Values from 1 to 20, excluding multiples of 3: ");
        for(int i=1; i<=20; i++){
            if(i%3 == 0){
                continue;
            }
            System.out.println(i);
        }

        // 9. Usa break para detener un bucle cuando encuentres un número negativo en un array.

        /*
        * Pseudocódigo:
        * 1. Declarar e inicializar un Array de 5 elementos que sean de tipo double.
        * 2. Asignar valores a esos 5 elementos.
        * 3. Declarar un for each que recorra el Array.
        * 4. Declarar una condición if, que cuando encuentre un número negativo, detenga el bucle con break.
        * 5. Si eso no sucede, dentro del bucle for, mostrar por consola cada valor.
        * */

        System.out.println("\n--- Exercise #9 ---");
        System.out.println("Array values excluding negative numbers: ");
        double[] array = new double[5];
        array[0] = 10.5;
        array[1] = 15.7;
        array[2] = 0.57;
        array[3] = -7.25;
        array[4] = 10.77;
        for(double element:array){
            if(element<0){
                break;
            }
            System.out.println(element);
        }

        // 10. Crea un programa que calcule el factorial de un número dado.

        /*
        * Pseudocódigo:
        * 1. Solicitar al usuario que ingrese un número para calcular el factorial correspondiente.
        * 2. Declarar e inicializar una variable encargada de almacenar ese número.
        * 3. Declarar e inicializar una variable llamada "total" que sea igual a 1.
        * 4. Declarar un bucle for que inicie desde 1 hasta el número ingresado por el usuario.
        * 5. Multiplicar el índice por el total secuencialmente.
        * 6. Cuando se acabe el bucle, mostrar por consola el resultado.
        * */

        System.out.println("\n--- Exercise #10 ---");
        System.out.println("Welcome to the factorial calculator!\nPlease, enter an integer number:");
        var factorial = input.nextInt();
        var total = 1;
        for(int i=1; i<=factorial; i++){
            total *= i;
        }
        System.out.println("The factorial (n!) of " + factorial + " is:" + total);
    }
}