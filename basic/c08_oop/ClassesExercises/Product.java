package basic.c08_oop.ClassesExercises;

public class Product {

    // Atributos
    String name;
    double price;

    // Constructor
    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }

    // Métodos
    public double discount (double percent){
        this.price = this.price - (this.price*percent)/100;
        return this.price;
    }
}
