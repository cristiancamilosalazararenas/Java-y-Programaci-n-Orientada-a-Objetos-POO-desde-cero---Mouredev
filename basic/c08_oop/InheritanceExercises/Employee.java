package basic.c08_oop.InheritanceExercises;

public class Employee {
    // Atributos.
    private String name;
    private double salary;

    // Constructor.
    public Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    // Métodos getters y setters.
    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getSalary(){
        return this.salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }
}