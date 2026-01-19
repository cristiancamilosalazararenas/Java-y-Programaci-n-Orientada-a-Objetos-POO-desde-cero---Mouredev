package MyExercises.test_oop;

import MyExercises.oop.Person;

public class Classes {

    public static void main(String[] args) {

        var person = new Person("Cristian", 25, "123456789A");

//        person.name = "Cristian";
//        person.age = 25;

        person.sayHello();

//        person.name = "Cristian Salazar";
//        System.out.println(person.name);
    }
}