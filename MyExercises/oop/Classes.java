package MyExercises.oop;

public class Classes {

    public static void main(String[] args) {

        var person = new Person("Cristian", 25);

//        person.name = "Cristian";
//        person.age = 25;

        person.sayHello();

        person.name = "Cristian Salazar";

        System.out.println(person.name);
    }
}