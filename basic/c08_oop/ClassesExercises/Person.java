package basic.c08_oop.ClassesExercises;

public class Person {

    // Atributos
    String name;
    int age;

    // Constructor
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    // Métodos
    public void showData(){
        System.out.println("Name: " + this.name + ".\nAge: " + this.age + ".");
    }
}
