package basic.c08_oop.InheritanceExercises;

public class Vehicle {
    // Atributos.
    private String brand;
    private String model;

    // Constructor.
    public Vehicle (String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    // Métodos getters y setters.
    public String getBrand(){
        return this.brand;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public String getModel(){
        return this.model;
    }

    // Otros métodos.
    public String move(){
        return "The " + this.brand + " " + this.model + " is moving.";
    }
}