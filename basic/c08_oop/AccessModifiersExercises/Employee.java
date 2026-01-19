package basic.c08_oop.AccessModifiersExercises;

public class Employee {

    // Atributo.
    private double salary;

    // Constructor.
    public Employee (double salary){
        this.salary = salary;
    }

    // Métodos getters y setters.
    public double getSalary(){
        return this.salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    // Otros métodos
    public void raiseSalary(double percent){
        if (percent > 0){
            double salary = 0;
            salary = ((this.salary * percent) / 100) + this.salary;
            this.setSalary(salary);
        } else{
            System.out.println("Please enter a valid percent.");
        }
    }
}
