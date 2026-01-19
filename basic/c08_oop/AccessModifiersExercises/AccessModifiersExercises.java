package basic.c08_oop.AccessModifiersExercises;

/*
Clase 60 - Ejercicios: Modificadores de acceso
Vídeo: https://youtu.be/JOAqpdM36wI?t=23202
*/

import java.util.Scanner;

public class AccessModifiersExercises {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Crea una clase Person con atributos privados name y age. Usa los métodos getName(), setName(), getAge() y setAge() para asignar y mostrar valores desde otra clase.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Person.
        * 2. Crear los atributos privados name y age.
        * 3. Crear un constructor que reciba como parámetros los atributos name y age.
        * 4. Crear los métodos getters y setters correspondientes.
        * 5. Crear una instancia de esa clase y enviar los parámetros correspondientes.
        * 6. Mostrarle al usuario los datos actuales de esa instancia usando los getters y solicitarle que asigne nuevos valores usando los setters.
        * 7. Mostrarle al usuario los nuevos datos usando los getters.
        * */

        System.out.println("--- Exercise #1 ---");
        Person person = new Person("Cristian Salazar Arenas", 25);
        System.out.println("Current data:\nName: " + person.getName() + ".\nAge: " + person.getAge() + ".\n");
        System.out.println("Please enter new values for both name and age!\nName: ");
        String name = input.nextLine();
        System.out.println("Age: ");
        int age = input.nextInt();
        input.nextLine();
        person.setName(name);
        person.setAge(age);
        System.out.println("Both name and age have been updated!\n");
        System.out.println("Current data:\nName: " + person.getName() + ".\nAge: " + person.getAge() + ".\n");

        // 2. Crea una clase Product con el atributo privado price. Añade el método setPrice(double price) que solo permita precios mayores a 0.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Product.
        * 2. Crear los atributos privados name y price.
        * 3. Crear un constructor que reciba como parámetros los atributos name y price.
        * 4. Crear los métodos getters y setters correspondientes para cada atributo teniendo en cuenta las características específicas del método setPrice(double price).
        * 5. Crear una instancia de esa clase y enviar los parámetros correspondientes.
        * 6. Mostrar por consola los datos actuales de esa instancia usando los métodos getters.
        * */

        System.out.println("--- Exercise #2 ---");
        System.out.println("Please enter the product values!\nName: ");
        name = input.nextLine();
        System.out.println("Price: ");
        double price = input.nextDouble();
        input.nextLine();
        Product product = new Product(name, price);
        System.out.println("Current data:\nName: " + product.getName() + ".\nPrice: " +  product.getPrice() + ".\n");

        // 3. Crea una clase BankAccount con el atributo privado balance. Implementa los métodos deposit(double amount) y withdraw(double amount) que validen las cantidades correctamente.

        /*
        * Pseudocódigo:
        * 1. Crear una clase BankAccount.
        * 2. Crear los atributos privados username y balance.
        * 3. Crear un constructor que reciba como parámetro el atributo username.
        * 4. Crear los métodos getters y setters correspondientes para cada atributo.
        * 5. Crear los métodos deposit(double amount) y withdraw(double amount) que validen las cantidades correctamente.
        * 6. Crear una instancia de esa clase y enviar los parámetros correspondientes.
        * 7. Solicitar al usuario que haga un déposito, un retiro y mostrar la información actual de la cuenta bancaria.
        * */

        System.out.println("--- Exercise #3 ---");
        System.out.print("Please enter a new username:\nUsername: ");
        String username = input.nextLine();
        System.out.println("\nYou just have created a new username!\n");
        BankAccount bankAccount = new BankAccount(username);
        System.out.println("Current data:\nUsername: " + bankAccount.getUsername() + ".\nBalance: " + bankAccount.getBalance() + ".");
        System.out.print("How much money do you want to deposit?\nAmount: ");
        double amount = input.nextDouble();
        input.nextLine();
        bankAccount.deposit(amount);
        System.out.println("Current data:\nUsername: " + bankAccount.getUsername() + ".\nBalance: " + bankAccount.getBalance() + ".");
        System.out.println("How much money do you want to withdraw?\nAmount: ");
        amount = input.nextDouble();
        input.nextLine();
        bankAccount.withdraw(amount);
        System.out.println("Current data:\nUsername: " + bankAccount.getUsername() + ".\nBalance: " + bankAccount.getBalance() + ".");

        // 4. Crea una clase Book con el atributo privado title. Permite leerlo con el método getTitle() pero no modificarlo (sin setTitle()). El título debe asignarse solo por el constructor.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Book.
        * 2. Crear los atributos privados title y author.
        * 3. Crear un constructor que reciba como parámetros los atributos privados title y author.
        * 4. Crear los métodos getters y setters correspondientes para cada atributo exceptuando el método setTitle() y el método setAuthor().
        * 5. Crear una instancia de esa clase y enviar los parámetros correspondientes.
        * 6. Mostrar por consola la información de la instancia.
        * */

        System.out.println("--- Exercise #4 ---");
        System.out.println("Please enter the book values!\nTitle: ");
        String title = input.nextLine();
        System.out.println("Author: ");
        String author = input.nextLine();
        Book book = new Book(title, author);
        System.out.println("\nThese are the values you entered!\nTitle: " + book.getTitle() + ".\nAuthor: " + book.getAuthor() + ".\n");

        // 5. Crea una clase Temperature con el atributo privado celsius. El método setCelsius(double celsius) solo debe aceptar valores entre -100 y 100.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Temperature.
        * 2. Crear el atributo privado celsius.
        * 3. Crear un constructor vacío.
        * 4. Crear los métodos getters y setters correspondientes teniendo en cuenta las características del método setCelsius(double celsius).
        * 5. Crear una instancia de esa clase.
        * 6. Solicitar al usuario que ingrese un valor y posteriormente mostrarlo en consola.
        * */

        System.out.println("--- Exercise #5 ---");
        Temperature temperature = new Temperature();
        boolean exit = false;
        var option = 0;
        double celsius;
        do {
            System.out.println("Would you like to adjust the temperature?\n1)Yes.\n2)No.");
            option = input.nextInt();
            input.nextLine();
            switch(option){
                case 1:
                    System.out.println("Please enter the temperature:");
                    celsius = input.nextDouble();
                    input.nextLine();
                    temperature.setCelsius(celsius);
                    System.out.println("The value you entered is: " + temperature.getCelsius() + ".");
                    break;
                case 2:
                    exit = true;
                    break;
                default:
                    System.out.println("Please enter a valid value.");
            }
        } while (!exit);

        // 6. Crea una clase User con los atributos privados username y password. Implementa los métodos setUsername(String username), setPassword(String password) y checkPassword(String inputPassword) que compare contraseñas.

        /*
        * Pseudocódigo:
        * 1. Crear una clase User.
        * 2. Crear los atributos privados username y password.
        * 3. Crear un constructor vacío.
        * 4. Crear los métodos getters y setters correspondientes.
        * 5. Crear el método checkPassword(String inputPassword) teniendo en cuenta el contexto.
        * 6. Crear una instancia de esa clase sin enviar argumentos.
        * 7. Solicitar al usuario que ingrese los valores correspondientes y modificar los valores de los atributos.
        * 8. Preguntar al usuario si desea ingresar y solicitar la contraseña respondiendo finalmente con el método checkPassword(String inputPassword).
        * */

        System.out.println("--- Exercise #6 ---");
        User user = new User();
        System.out.println("Enter a username: ");
        username = input.nextLine();
        System.out.println("Enter a password: ");
        String password = input.nextLine();
        user.setUsername(username);
        user.setPassword(password);
        System.out.println("You have successfully registered!\nPlease enter your password: ");
        password = input.nextLine();
        user.checkPassword(password);

        // 7. Crea una clase Employee con el atributo privado salary. Agrega el método raiseSalary(double percent) que solo permita aumentos positivos.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Employee.
        * 2. Crear el atributo privado salary.
        * 3. Crear un constructor que reciba como parámetro el atributo privado salary.
        * 4. Crear los métodos setters y getters correspondientes según el contexto.
        * 5. Crear el método raiseSalary(double percent) teniendo en cuenta el contexto.
        * 6. Solicitar al usuario los valores correspondientes para poder crear una instancia de esa clase.
        * 7. Crear la instancia de esa clase.
        * 8. Solicitar al usuario que aumente el salario de la instancia.
        * 9. Mostrar por consola cuánto aumento el salario.
        * */

        System.out.println("--- Exercise #7 ---");
        System.out.println("Please enter the employee's salary: ");
        double salary = input.nextDouble();
        input.nextLine();
        Employee employee = new Employee(salary);
        System.out.println("Enter the percentage to increase the employee’s salary: ");
        double percent = input.nextDouble();
        input.nextLine();
        employee.raiseSalary(percent);
        System.out.println("This is the employee’s current salary:” " + employee.getSalary() + ".");

        // 8. Crea una clase Rectangle con los atributos privados width y height. Agrega setters y el método calculateArea() que devuelva el resultado de width * height.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Rectangle.
        * 2. Crear los atributos privados width y height.
        * 3. Crear un constructor que reciba como parámetros los valores para los atributos privados width y height.
        * 4. Crear los métodos getters y setters correspondientes.
        * 5. Crear el método calculateArea() que devuelva el resultado de width * height.
        * 6. Crear una instancia de la clase usando los valores dichos por el usuario.
        * 7. Mostrar por consola el área de ese rectángulo.
        * */

        System.out.println("\n--- Exercise #8 ---");
        System.out.print("This program calculates the area of a rectangle!\nPlease enter the width: ");
        double width = input.nextDouble();
        input.nextLine();
        System.out.print("Now enter the height: ");
        double height = input.nextDouble();
        input.nextLine();
        Rectangle rectangle = new Rectangle(width, height);
        System.out.println("You have successfully created a rectangle!\nThe area of the rectangle is: " + rectangle.calculaArea() + ".\n");

        // 9. Crea una clase Student con el atributo privado grade. Agrega los métodos setGrade(int grade) y isPassed() que retorne true si la nota es mayor o igual a 60.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Student.
        * 2. Crear los atributos privados name y grade.
        * 3. Crear un constructor vacío.
        * 4. Crear los métodos getters y setters correspondientes.
        * 5. Crear el método isPassed() que retorne true si la nota es mayor o igual a 60.
        * 6. Crear una instancia de esa clase sin enviarle argumentos.
        * 7. Solicitar al usuario que ingrese por consola aquellos valores como el nombre y la calificación.
        * 8. Mostrar por consola al usuario si el estudiante pasó o no el exámen.
        * */

        System.out.println("--- Exercise #9 ---");
        Student student = new Student();
        System.out.print("This program checks if a student either passed or failed a test!\nEnter the student's name: ");
        name = input.nextLine();
        System.out.print("Now enter the student's grade: ");
        double grade = input.nextDouble();
        input.nextLine();
        student.setName(name);
        student.setGrade(grade);
        System.out.println("After successfully checking our system we came to the conclusion that the student " + student.getName() + " has " + student.answer());

        // 10. Crea una clase Car con el atributo privado speed. Agrega los métodos accelerate(int amount) que aumente la velocidad (máximo 120) y brake(int amount) que reduzca la velocidad (mínimo 0).

        /*
        * Pseudocódigo:
        * 1. Crear una clase Car.
        * 2. Crear un atributo privado speed.
        * 3. Crear un constructor vacío.
        * 4. Crear el método getter y los métodos accelerate(int amount) que aumente la velocidad (máximo 120) y brake (int amount) que reduzca la velocidad (mínimo 0).
        * 5. Crear una instancia de esa clase sin enviarle argumentos.
        * 6. Solicitar al usuario que acelere y frene el vehículo.
        * 7. Mostrar por consola el resultado.
        * */

        System.out.println("--- Exercise #10 ---");
        Car car = new Car ();
        System.out.println("This program can both increase and decrease the speed of a vehicle!");
        boolean menu = true;
        int speed;
        do{
            System.out.print("Please select an option:\n1)Increase the speed of the vehicle.\n2)Decrease the speed of the vehicle.\n3)Exit.\nSelected option: ");
            option = input.nextInt();
            input.nextLine();
            switch (option){
                case 1:
                    System.out.print("Enter the amount you want to increase the speed of the vehicle by: ");
                    speed = input.nextInt();
                    input.nextLine();
                    System.out.println(car.accelerate(speed));
                    break;
                case 2:
                    System.out.print("Enter the amount you want to decrease the speed of the vehicle by: ");
                    speed = input.nextInt();
                    input.nextLine();
                    System.out.println(car.brake(speed));
                    break;
                case 3:
                    System.out.println("You have exited the program!");
                    menu = false;
                    break;
                default:
                    System.out.println("Please enter a valid option.");
                    break;
            }
        } while(menu);
    }
}