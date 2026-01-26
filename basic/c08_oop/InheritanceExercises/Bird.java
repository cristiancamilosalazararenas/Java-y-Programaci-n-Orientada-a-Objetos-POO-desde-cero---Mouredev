package basic.c08_oop.InheritanceExercises;

public class Bird extends Animal{
    // Constructor vacío.
    public Bird(){

    }

    // Otros métodos.
    public String fly(){
        return "flies.";
    }

    @Override
    public String makeSound(){
        return "Bird Class: The bird says 'Tweet'!";
    }
}