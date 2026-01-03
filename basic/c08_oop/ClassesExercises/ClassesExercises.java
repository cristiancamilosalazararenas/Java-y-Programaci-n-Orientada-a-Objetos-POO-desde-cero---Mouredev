package basic.c08_oop.ClassesExercises;

/*
Clase 58 - Ejercicios: Clases y objetos
Vídeo: https://youtu.be/JOAqpdM36wI?t=21434
*/

public class ClassesExercises {

    public static void main(String[] args) {

        // 1. Crea una clase Book con atributos title y author. Crea un objeto y muestra sus datos.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Book.
        * 2. Definir en la clase Book los atributos title y author.
        * 3. Instanciar la clase Book para crear un objeto sin asignarle valores.
        * 4. Mostrar los datos del objeto por consola.
        * */

        System.out.println("--- Exercise #1 ---");
        Book book_1 = new Book();
        System.out.println("The object 'book_1' contains the following information:\n" + "Title: " + book_1.title + ".\n" + "Author: " + book_1.author + ".");

        // 2. Crea una clase Dog con un metodo bark() que imprima su sonido.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Dog.
        * 2. Definir en la clase Dog el metodo bark() que imprima el sonido de un perro.
        * 3. Llamar al metodo bark() en la función main.
        * */

        System.out.println("\n--- Exercise #2 ---");
        Dog dog_1 = new Dog();
        System.out.print("The dog says: ");
        dog_1.bark();

        // 3. Añade un constructor a la clase Book que reciba title y author.

        /*
        * Pseudocódigo:
        * 1. Crear un constructor que no reciba parámetros para que el primer ejercicio siga funcionando.
        * 2. Crear un constructor que reciba como parámetros title y author. Además, aplicar las buenas prácticas.
        * 3. Instanciar la clase book para crear un nuevo objeto asignándole valores.
        * 4. Mostrar los datos del nuevo objeto por consola.
        * */

        System.out.println("\n--- Exercise #3 ---");
        Book book_2 = new Book("Cien Años de Soledad", "Gabriel García Márquez");
        System.out.println("The object 'book_2' contains the following information:\n" + "Title: " + book_2.title + ".\n" + "Author: " + book_2.author + ".");

        // 4. Crea una clase Car con atributos brand y model y un metodo showData().

        /*
        * Pseudocódigo:
        * 1. Crear una clase Car.
        * 2. Definir en la clase Car los atributos brand y model.
        * 3. Crear un constructor que reciba como parámetros brand y model aplicando buenas prácticas.
        * 4. Definir en la clase Car el metodo showData() encargada de imprimir por consola la información del objeto.
        * 5. Instanciar la clase Car en la función main asignando sus respectivos valores.
        * 6. Llamar a la función showData().
        * */

        System.out.println("\n--- Exercise #4 ---");
        Car car_1 = new Car("Ferrari","2025");
        System.out.println("The object 'car_1' contains the following information: ");
        car_1.showData();

        // 5. Crea una clase Student con atributo score y un metodo que diga si aprobó (mayor o igual a 60).

        /*
        * Pseudocódigo:
        * 1. Crear una clase Student.
        * 2. Definir en la clase Student un atributo score.
        * 3. Crear un constructor que reciba como parámetro score aplicando buenas prácticas.
        * 4. Definir en la clase Student un metodo que diga si aprobó.
        * 5. Instanciar la clase Student en la función main asignando su respectivo valor.
        * 6. Llama a la función approved().
        * */

        System.out.println("\n--- Exercise #5 ---");
        Student student_1 = new Student(61);
        System.out.println("The following exercise checks if a student passes or fails a test!");
        System.out.println("Student score: " + student_1.score + ".");
        student_1.passed();

        // 6. Crea una clase BankAccount con atributo balance y un metodo deposit() que sume el saldo.

        /*
        * Pseudocódigo:
        * 1. Crear una clase BankAccount.
        * 2. Definir en la clase BankAccount un atributo balance.
        * 3. Crear un constructor que reciba como parámetro balance aplicando buenas prácticas.
        * 4. Definir en la clase BankAccount un metodo que le permita depositar más dinero en el balance.
        * 5. Instanciar la clase BankAccount en la función main asignando su respectivo valor.
        * 6. Mostrar por consola el saldo anterior, después llamar la función deposit() e ingresar un valor. Por último, mostrar el nuevo saldo.
        * */

        System.out.println("\n--- Exercise #6 ---");
        BankAccount bankAccount_1 = new BankAccount(115.750);

        // 7. Crea una clase Rectangle con métodos para calcular el área y el perímetro.

        // 8. Crea una clase Worker que reciba nombre y salario, y un metodo para mostrar su salario.

        // 9. Crea varios objetos Person y guárdalos en un ArrayList.

        // 10. Crea una clase Product y un metodo que aplique un descuento sobre su precio.
    }
}
