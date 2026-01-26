package basic.c08_oop.InheritanceExercises;

/*
Clase 62 - Ejercicios: Herencia
Vídeo: https://youtu.be/JOAqpdM36wI?t=24373
*/

import java.util.ArrayList;
import java.util.Scanner;

public class InheritanceExercises {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Crea una clase Vehicle con un método move(). Luego crea una subclase Car que herede de Vehicle y agrega el método honk().
        /*
        * Pseudocódigo:
        * 1. Crear una clase Vehicle.
        * 2. Crear los atributos privados brand y model.
        * 3. Crear un constructor que reciba como parámetros los atributos privados brand y model.
        * 4. Crear los métodos setters y getters correspondientes.
        * 5. Crear el método move().
        * 6. Crear una subclase Car que herede de Vehicle.
        * 7. Crear el método honk().
        * 8. Crear una instancia de la clase Car enviándole como argumentos los valores establecidos por el usuario.
        * 9. Imprimir por consola los métodos move() y honk().
        * */

        System.out.print("---Exercise #1---\n\nThis program is able to make both a car move and honk!\nPlease enter the car's brand: ");
        String brand = scanner.nextLine();
        System.out.print("Now enter the car's model: ");
        String model = scanner.nextLine();
        Car car = new Car (brand, model);
        System.out.println(car.move());
        System.out.println(car.honk());

        // 2. Define una clase Person con los atributos name y age. Luego crea una clase Student que agregue el atributo grade y un método study().

        /*
        * Pseudocódigo:
        * 1. Crear una clase Person.
        * 2. Crear los atributos privados name y age.
        * 3. Crear un constructor que reciba como parámetros los atributos privados name y age.
        * 4. Crear los métodos getters y setters correspondientes.
        * 5. Crear una subclase Student que herede de Person.
        * 6. Crear un atributo privado grade.
        * 7. Crear el constructor correspondiente.
        * 8. Crear el método study().
        * 9. Solicitar al usuario que ingrese por consola los valores que desea establecer para el estudiante.
        * 10. Crear una instancia de la clase Student enviándole como argumentos los valores establecidos por el usuario.
        * 11. Imprimir por consola el método study().
        * */

        System.out.print("\n---Exercise #2---\n\nThis program can make a student study!\nPlease enter the student's name: ");
        String studentName = scanner.nextLine();
        System.out.print("Now enter the student's age: ");
        int studentAge = scanner.nextInt();
        scanner.nextLine();
        System.out.print("To finish, enter the student's grade: ");
        double studentGrade = scanner.nextDouble();
        scanner.nextLine();
        Student student = new Student (studentName, studentAge, studentGrade);
        System.out.println(student.study()+"\n");

        // 3. Crea una clase Animal con el método makeSound(). Haz que Dog diga “Woof” y Cat diga “Meow” sobrescribiendo ese método.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Animal.
        * 2. Crear el método makeSound().
        * 3. Crear una subclase Dog que herede de Animal.
        * 4. Sobreescribir el método makeSound() para que Dog diga "Woof".
        * 5. Crear una subclase Cat que herede de Animal.
        * 6. Sobreescribir nuevamente el método makeSound() para que Cat diga "Meow".
        * 7. Mostrar por consola las diferentes respuestas que puede tener ese método.
        * */

        System.out.println("--- Exercise #3 ---\n\nThis program can make a dog say 'Woof' and a cat say 'Meow'!");
        Animal animal = new Animal();
        Dog dog = new Dog();
        Cat cat = new Cat();
        System.out.println(animal.makeSound());
        System.out.println(dog.makeSound());
        System.out.println(cat.makeSound());

        // 4. La clase Employee tiene los atributos name y salary. Manager hereda de Employee y agrega el atributo department.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Employee.
        * 2. Crear los atributos privados name y salary.
        * 3. Crear un constructor que reciba como parámetros los valores correspondientes para los atributos privados name y salary.
        * 4. Crear los métodos getters y setters correspondientes.
        * 5. Crear una subclase Manager que herede de Employee.
        * 6. Crear un atributo privado department.
        * 7. Crear un constructor que reciba como parámetros los valores correspondientes para los atributos privados name, salary y department.
        * 8. Crear los métodos setters y getters correspondientes.
        * 9. Solicitar al usuario los valores que desea asignar para una instancia de la clase Manager.
        * 10. Imprimir el resultado por consola.
        * */

        System.out.print("--- Exercise #4 ---\n\nThis program can create instances of the 'Manager' class!\nPlease enter the manager's name: ");
        String managerName = scanner.nextLine();
        System.out.print("Now enter the manager's salary: ");
        double managerSalary = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("To finish, enter the manager's department: ");
        String managerDepartment = scanner.nextLine();
        Manager manager = new Manager(managerName, managerSalary, managerDepartment);
        System.out.println("\nThis is the data you've entered:\nManager's name: " +  manager.getName() + ".\nManager's salary: " + manager.getSalary() + ".\nManager's department: " + manager.getDepartment() + ".");

        // 5. Crea una clase abstracta Shape con un método calculateArea(). Luego implementa ese método en Circle y Rectangle.

        /*
        * Pseudocódigo:
        * 1. Crear una clase abstracta Shape.
        * 2. Crear un constructor vacío.
        * 3. Crear el método abstracto calculateArea().
        * 4. Crear una subclase Circle que herede de Shape.
        * 5. Crear el atributo privado radius.
        * 6. Crear un constructor que reciba como parámetro el valor correspondiente para el atributo privado radius.
        * 7. Crear los métodos getters y setters correspondientes.
        * 8. Sobreescribir e implementar de una manera distinta el método calculateArea().
        * 9. Crear una subclase Rectangle que herede de Shape.
        * 10. Crear los atributos privados width y height.
        * 11. Crear un constructor que reciba como parámetros los valores correspondientes para los atributos width y height.
        * 12. Crear los métodos getters y setters correspondientes.
        * 13. Sobreescribir e implementar de una manera distinta el método calculateArea().
        * 14. Solicitar al usuario los valores que desea asignar para las instancias de las clases Circle y Rectangle.
        * 15. Imprimir por consola el valor de sus áreas.
        * */

        System.out.print("--- Exercise #5 ---\n\nThis program calculates the area of circles and rectangles!\nPlease enter the circle's radius: ");
        double circleRadius = scanner.nextDouble();
        scanner.nextLine();
        Circle circle = new Circle(circleRadius);
        System.out.print("Now enter the rectangle's width: ");
        double rectangleWidth = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("To finish, enter the rectangle's height: ");
        double rectangleHeight = scanner.nextDouble();
        scanner.nextLine();
        Rectangle rectangle = new Rectangle(rectangleWidth, rectangleHeight);
        System.out.println("Thanks for entering all of the required data!\n");
        System.out.println("Circle's area: " + circle.calculateArea() + ".\nRectangle's area: " + rectangle.calculateArea() + ".\n");

        // 6. Crea una clase Bird con el método fly(). Luego crea Eagle que sobrescriba fly() pero también llame al método original con super.fly().

        /*
        * Pseudocódigo:
        * 1. Crear una clase Bird.
        * 2. Crear un constructor vacío.
        * 3. Crear el método fly().
        * 4. Crear una subclase Eagle que herede de Bird.
        * 5. Crear un constructor vacío.
        * 6. Sobreescribir el método fly(), pero que también llame al método original con super.fly().
        * 7. Imprimir por consola los resultados de llamar a los métodos fly() original y fly() sobreescrito.
        * */

        System.out.println("--- Exercise #6 ---\n\nThis program makes an eagle fly!");
        Bird bird = new Bird();
        Eagle eagle = new Eagle();
        System.out.println("Bird's original method: " + bird.fly());
        System.out.println("Eagle's override method: " + eagle.fly());

        // 7. Haz una clase Device con un constructor que imprima “Device created”. Luego crea Phone que herede de Device y en su constructor imprima “Phone ready”.

        /*
        * Pseudocódigo:
        * 1. Crear una clase Device.
        * 2. Crear un constructor vacío que imprima "Device created".
        * 3. Crear una subclase Phone que herede de Device.
        * 4. Crear un constructor vacío que imprima "Phone ready".
        * 5. Instanciar la clase Phone.
        * */

        System.out.println("\n--- Exercise #7 ---\n");
        Phone phone = new Phone();

        // 8. Account tiene un saldo y métodos para deposit() y withdraw(). SavingsAccount hereda y agrega un método addInterest().

        /*
        * Pseudocódigo:
        * 1. Crear una clase Account.
        * 2. Crear los atributos privados username y balance.
        * 3. Crear un constructor que reciba como parámetros los valores correspondientes para los atributos privados username y balance.
        * 4. Crear los métodos getters y setters correspondientes.
        * 5. Crear los métodos deposit() y withdraw() teniendo en cuenta las diferentes condiciones esenciales.
        * 6. Crear una subclase SavingsAccount que herede de Account.
        * 7. Crear el constructor correspondiente.
        * 8. Crear un método addInterest().
        * */

        System.out.print("\n--- Exercise #8 ---\n\nThis program shows how a savings account works!\nPlease enter your username: ");
        String username = scanner.nextLine();
        SavingsAccount savingsAccount = new SavingsAccount(username, 0, 5);
        System.out.print("Now enter the amount of money you want to deposit into the savings account: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println(savingsAccount.deposit(amount));
        System.out.print("To finish, enter the amount of money you want to withdraw from the savings account: ");
        amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println(savingsAccount.withdraw(amount));
        System.out.println("Taking into account that the interest rate our company offers is 5% and your current savings account balance is $" + savingsAccount.getBalance() + ".\n" + savingsAccount.addInterest());

        // 9. Crea una clase Vehicle y tres subclases: Car, Bike y Truck, cada una con un método describe() sobrescrito.

        /*
        * Pseudocódigo:
        * 1. Crear una clase abstracta Vehicle.
        * 2. Crear un constructor vacío.
        * 3. Crear un método abstracto describe().
        * 4. Crear una subclase Car que herede de Vehicle.
        * 5. Crear el constructor correspondiente.
        * 6. Sobreescribir el método describe().
        * 7. Crear una subclase Bike que herede de Vehicle.
        * 8. Crear el constructor correspondiente.
        * 9. Sobreescribir el método describe().
        * 10. Crear una subclase Truck que herede de Vehicle.
        * 11. Crear el constructor correspondiente.
        * 12. Sobreescribir el método describe().
        * 13. Imprimir por consola la respuesta generada por todos los métodos al llamarlos.
        * */

        System.out.println("\n--- Exercise #9 ---\n");
        Carro carro = new Carro();
        Bicicleta bicicleta = new Bicicleta();
        Camion camion = new Camion();
        System.out.println("Car's describe() method: " + carro.describe() + "\nBike's describe() method: " + bicicleta.describe() + "\nTruck's describe() method: " + camion.describe() + "\n");

        // 10. Crea un ArrayList<Animal> que contenga instancias de Dog, Cat y Bird. Recorre la lista y llama a makeSound().

        /*
        * Pseudocódigo:
        * 1. Sobreescribir el método makeSound() en la clase Bird.
        * 2. Crear una instancia de cada clase.
        * 3. Crear un ArrayList<Animal> y añadirle esas instancias.
        * 4. Recorrer la lista e imprimir por consola el método makeSound() de cada una.
        * */

        System.out.println("--- Exercise #10 ---\n");
        Dog dog1 = new Dog();
        Cat cat1 = new Cat();
        Bird bird1 = new Bird();
        ArrayList<Animal> animales = new ArrayList<>();
        animales.add(dog1);
        animales.add(cat1);
        animales.add(bird1);
        for(Animal animalito : animales){
            System.out.println(animalito.makeSound());
        }
    }
}