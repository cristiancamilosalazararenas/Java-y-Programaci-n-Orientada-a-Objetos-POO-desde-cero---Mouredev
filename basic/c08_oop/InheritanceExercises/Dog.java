package basic.c08_oop.InheritanceExercises;

public class Dog extends Animal {
    // Otros métodos
    @Override
    public String makeSound(){
        return "Dog class: The dog says 'Woof'!";
    }
}