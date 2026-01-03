package basic.c02_operators;

/*
Clase 23 - Ejercicios: Operadores
Vídeo: https://youtu.be/JOAqpdM36wI?t=8085
*/

public class OperatorsExercises {

    public static void main(String[] args) {

        // 1. Crea una variable con el resultado de cada operación aritmética.

        /*
         * PSEUDOCÓDIGO:
         * 1) Crear dos constantes que almacenen números enteros
         * 2) Almacenar en diferentes variables la +, -, *, ÷ y % de esas dos constantes
         * 3) Mostrar en la terminal todos los resultados aritméticos
         * */

        final int num1 = 23;
        final int num2 = 15;
        var addition = num1 + num2; // --> 38
        var subtraction = num1 - num2; // --> 8
        var multiplication = num1 * num2; // --> 345
        var division = num1 / num2; // --> 1 (both numbers are integers)
        var modulus = num1 % num2; // --> 8
        System.out.println("\n--Practicing arithmetic operators--\n");
        System.out.println("23 + 15: " + addition + ".");
        System.out.println("23 - 15: " + subtraction + ".");
        System.out.println("23 * 15: " + multiplication + ".");
        System.out.println("23 ÷ 15: " + division + ".");
        System.out.println("23 % 15: " + modulus + ".");

        // 2. Crea una variable para cada tipo de operación de asignación.

        /*
        * PSEUDOCÓDIGO:
        * 1) Creamos y definimos el valor a una variable con el nombre "num"
        * 2) Usamos el operador de asignación "+=" y le sumamos 2 a ese número
        * 3) Mostramos en la terminal el resultado
        * 4) Seguimos los mismos pasos con los operadores de asignación -=, *=, /=, %= e =
        * */

        var num = 10;
        num += 2;
        System.out.println("--Practicing assignment operators--");
        System.out.println("10 += 2: " + num);
        num -= 2;
        System.out.println("12 -= 2: " + num);
        var factorial = 1;
        for (int i=1; i<=5; i++){
            factorial *= i;
        }
        System.out.println("5! (We used *=): " + factorial);
        num /= 2;
        System.out.println("10 ÷= 2: " + num);
        num %= 5;
        System.out.println("5 %= 5: " + num); // El residuo nos da cero.

        // 3. Imprime 3 comparaciones verdaderas con diferentes operadores de comparación.

        /*
        * 1) Imprimimos una comparación verdadera usando ==
        * 2) Imprimimos una comparación verdadera usando <=
        * 3) Imprimimos una comparación verdadera usando >
        * 4) Imprimimos una comparación verdadera usando !=
        * 5) Imprimimos una comparación verdadera usando >=
        * 6) Imprimimos una comparación verdadera usando <
        * */
        System.out.println("--Practicing comparison operators--");
        System.out.println("5 = 10 ÷ 2? " + (5 == 10 / 2));
        System.out.println("4 <= 5? " + (4 <= 5));
        System.out.println("100 > 10? " + (100 > 10));
        if (130 != 300){
            System.out.println("130 != 300? " + (130 != 300));
        }
        System.out.println("150 >= 151? " + (151 >= 150));
        System.out.println("0 < 1? " + (0 < 1));

        // 4. Imprime 3 comparaciones falsas con diferentes operadores de comparación.

        /*
        * 1) Imprimimos una comparación falsa usando !=
        * 2) Imprimimos una comparación falsa usando >=
        * 3) Imprimimos una comparación falsa usando <
        * */

        System.out.println("10 != 10? " + (10 != 10));
        System.out.println("100 >= 101? " + (100 >= 101));
        System.out.println("300 < 140? " + (300 < 140));

        // 5. Utiliza el operador lógico and.

        /*
        * 1) Creamos una variable llamada nombre, que almacene el nombre
        * 2) Creamos una variable llamada edad, que almacene la edad
        * 3) Creamos una variable llamada estatura, que almacene la estatura
        * 4) Creamos una condición if que se ejecute si la persona es mayor de edad y si supera los 170 cm de estatura e imprima algo en la terminal
        * 5) Si la persona no es mayor de edad o no cumple con la estatura, usamos un else para decir que no es mayor de edad
        * */

        String name = "Cristian Salazar";
        int age = 24;
        var height = 177.5;
        System.out.println("--Practicing logical operators--");
        if (age >= 18 && height > 170){
            System.out.println(name + " is of legal age and is " + height + " tall.");
        }
        else{
            System.out.println(name + " does not meet the established age or height.");
        }

        // 6. Utiliza el operador lógico or.

        /*
        * PSEUDOCÓDIGO:
        * 1) Crearé una variable booleana que me diga si la persona es un estudiante
        * 2) Crearé una variable booleana que me diga si la persona es un docente
        * 3) Crearé una condición que se ejecute si el usuario es un estudiante o un profesor y le imprima "Usted puede pedir prestado libros"
        * 4) Si ninguna de las expresiones lógica es verdadera, imprimiré a través de un else, "Usted no puede pedir prestados libros"
        * */

        boolean student = false;
        boolean professor = true;
        if (student || professor){
            System.out.println("As a member of our university, you are entitled to borrow books.");
        }
        else {
            System.out.println("You are not allowed to borrow books.");
        }

        // 7. Combina ambos operadores lógicos.

        /*
        * PSEUDOCÓDIGO:
        * 1) Creamos una variable booleana llamada registered
        * 2) Creamos una variable booleana llamada member
        * 3) Creamos una condición que combine los operadores lógicos AND y OR
        * 4) Si la toma de decisiones es verdadera, imprimimos en la terminal "Usted puede acceder al curso gratuito".
        * 5) Si la toma de decisiones es falsa, imprimimos en la terminal "Antes de acceder al curso, debe primero registrarse".
        * */

        boolean registered = true;
        boolean member = false;
        if ((registered && member) || (registered && !member)){
            System.out.println("You are allowed to watch the course.");
        }
        else{
            System.out.println("You must be registered to watch the course.");
        }

        // 8. Añade alguna negación.

        /*
        * PSEUDOCÓDIGO:
        * 1) Crear una variable que almacene boolean llamada vegano
        * 2) Crear una condición que almacene el operador lógico not
        * 3) Si la condición es false, se ejecuta y debe mostrar "Ud no es vegetariano"
        * 4) Si la condición es true, se ejecuta el else y debe mostrar "Ud es vegetariano"
        * */

        boolean vegetarian = true;
        if (!vegetarian){
            System.out.println("You are not vegetarian.");
        }
        else{
            System.out.println("You are vegetarian.");
        }

        // 9. Imprime 3 ejemplos de uso de operadores unarios.

        /*
        * 1) Crear un for en el que su iterador inicie desde cero
        * 2) Imprimir los números del 0 al 10 usando ese iterado y el operador unario ++
        * */
        System.out.println("--Practicing unary operators--");
        System.out.println("Numbers from 0 to 10:");
        for(int i=0; i<=10; i++){
            System.out.println(i);
        }
        System.out.println("Numbers from 10 to 0:");
        for(int i=10; i>=0; i--){
            System.out.println(i);
        }
        int a = 0;
        System.out.println("What ++a will print if a = 0?");
        System.out.println(++a);

        // 10. Combina operadores aritméticos, de comparación y lógicos.

        String word = "Apple";
        int quantity = 4;
        if ((word == "Apple") && (quantity+1 == 5)){
            System.out.println("You bought " + quantity + " apples.");
        }
    }
}
