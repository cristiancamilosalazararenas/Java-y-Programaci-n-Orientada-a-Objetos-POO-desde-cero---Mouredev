package basic.c08_oop.InheritanceExercises;

public class Car extends Vehicle {
    // Constructor.
    public Car(String brand, String model){
        super(brand, model);
    }

    // Otros métodos.
    public String honk(){
        return "The " + this.getBrand() + " " + this.getModel() + " honks.";
    }
}