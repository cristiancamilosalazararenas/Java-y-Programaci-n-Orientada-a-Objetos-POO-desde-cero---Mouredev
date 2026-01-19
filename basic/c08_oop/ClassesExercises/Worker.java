package basic.c08_oop.ClassesExercises;

public class Worker {

    // Atributos
    String name;
    double salary;

    // Constructor
    public Worker (String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    // Métodos
    public double showSalary(){
        return this.salary;
    }
}