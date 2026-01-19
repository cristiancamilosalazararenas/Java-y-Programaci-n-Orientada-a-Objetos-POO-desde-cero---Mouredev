package basic.c08_oop.ClassesExercises;

/*
Clase 58 - Ejercicios: Clases y objetos
Vídeo: https://youtu.be/JOAqpdM36wI?t=21434
*/

import java.util.ArrayList;
import java.util.Scanner;

public class ClassesExercises {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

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
        System.out.println("Current balance: " + bankAccount_1.balance + ".");
        System.out.println("Insert the amount of money you want to deposit: ");
        double depositAmount = input.nextDouble();
        bankAccount_1.deposit(depositAmount);
        System.out.println("New balance: " + bankAccount_1.balance + ".\n");

        // 7. Crea una clase Rectangle con métodos para calcular el área y el perímetro.

        /*
        * Pseudocódigo:
        * 1. Crear una clase llamada Rectangle.
        * 2. Crear los atributos base y height.
        * 3. Crear el constructor.
        * 4. Crear un metodo encargado de calcular el área.
        * 5. Crear un metodo encargado de calcular el perímetro.
        * 6. Crear una instancia de la clase enviando los parámetros correspondientes.
        * 7. Calcular el área y el perímetro de ese rectángulo llamando a los métodos correspondientes e imprimir en consola.
        * */

        System.out.println("--- Exercise #7 ---");
        Rectangle rectangle = new Rectangle(10.0, 6.0);
        System.out.println("This exercise calculates the area and perimeter of a rectangle!\nBase: " + rectangle.base + "\nHeight: " + rectangle.height + ".10,0");
        System.out.println("Area: " + rectangle.calculateArea() + ".\n" + "Perimeter: " + rectangle.calculatePerimeter() + ".\n");

        // 8. Crea una clase Worker que reciba nombre y salario, y un metodo para mostrar su salario.

        /*
        * Pseudocódigo:
        * 1. Crear una clase llamada Worker.
        * 2. Crear los atributos name y salary.
        * 3. Crear el constructor.
        * 4. Crear un metodo encargado de mostrar el salario.
        * 5. Crear una instancia de esa clase enviando los parámetros correspondientes.
        * 6. Mostrar el salario usando el metodo correspondiente.
        * */

        System.out.println("--- Exercise #8 ---");
        Worker worker = new Worker("Cristian Salazar", 2000000.0);
        System.out.println("Worker: " + worker.name + ".\n" + "Salary: " + worker.showSalary() + ".\n");

        // 9. Crea varios objetos Person y guárdalos en un ArrayList.

        /*
        * Pseudocódigo:
        * 1. Crear una clase llamada Person.
        * 2. Crear los atributos name y age.
        * 3. Crear el constructor.
        * 4. Crear el metodo showData().
        * 5. Crear varias instancias de esa clase y almacenarlos en un ArrayList.
        * 6. Mostrar la información de todas esas instancias llamando el metodo showData().
        * */

        System.out.println("--- Exercise #9 ---");
        Person person_1 = new Person("Cristian Salazar", 25);
        Person person_2 = new Person("Isabella Salazar", 18);
        Person person_3 = new Person("Pepito Perez", 36);
        Person person_4 = new Person("Daniela Restrepo", 29);
        Person person_5 = new Person("John McMurry", 67);
        ArrayList<Person> persons = new ArrayList<>();
        persons.add(person_1);
        persons.add(person_2);
        persons.add(person_3);
        persons.add(person_4);
        persons.add(person_5);
        for(int i=0; i<persons.size(); i++){
            System.out.println("Person #" + (i+1) + ":");
            persons.get(i).showData();
        }

        // 10. Crea una clase Product y un metodo que aplique un descuento sobre su precio.

        /*
        * Pseudocódigo:
        * 1. Crear una clase llamada Product.
        * 2. Crear los atributos name y price.
        * 3. Crear el constructor.
        * 4. Crear un metodo encargado de hacer descuentos sobre el precio del producto.
        * 5. Crear una instancia de esa clase usando los parámetros correspondientes.
        * 6. Aplicar un descuento a ese producto llamando al metodo correspondiente.
        * */

        System.out.println("\n--- Exercise #10 ---");
        Product product = new Product("PlayStation 5", 3500000.0);
        System.out.println("Enter a discount percentage:");
        var discountPercentage = input.nextDouble();
        System.out.println("Current price: " + product.price + ".");
        System.out.println("New current price: " + product.discount(discountPercentage) + ".");
    }
}