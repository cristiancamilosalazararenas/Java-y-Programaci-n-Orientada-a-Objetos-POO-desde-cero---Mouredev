package basic.c08_oop.InheritanceExercises;

public class Manager extends Employee{
    // Atributos.
    private String department;

    // Constructor.
    public Manager(String name, double salary, String department){
        super(name, salary);
        this.department = department;
    }

    // Métodos getters y setters.
    public String getDepartment(){
        return this.department;
    }

    public void setDepartment(String department){
        this.department = department;
    }
}