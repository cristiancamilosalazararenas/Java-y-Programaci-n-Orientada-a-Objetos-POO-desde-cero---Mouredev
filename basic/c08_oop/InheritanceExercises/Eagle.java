package basic.c08_oop.InheritanceExercises;

public class Eagle extends Bird{
    // Constructor.
    public Eagle(){
        super();
    }

    // Sobrescritura de otros métodos.
    @Override
    public String fly(){
        return "The eagle " + super.fly();
    }
}