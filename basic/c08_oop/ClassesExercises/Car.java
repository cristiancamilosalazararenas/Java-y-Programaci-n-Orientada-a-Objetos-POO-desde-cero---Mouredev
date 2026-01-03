package basic.c08_oop.ClassesExercises;

public class Car {
    // Atributos
    String brand;
    String model;

    // Constructor
    public Car(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    // Metodo
    public void showData(){
        System.out.println("Brand: " + this.brand + ".\n" + "Model: " + this.model + ".");
    }
}
