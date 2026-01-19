package basic.c08_oop.AccessModifiersExercises;

public class Product {

    // Atributos
    private String name;
    private double price;

    // Constructor
    public Product(String name, double price){
        this.name = name;
        this.setPrice(price);
    }

    // Métodos getters y setters
    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getPrice(){
        return this.price;
    }

    public void setPrice(double price){
        if(price>0){
            this.price = price;
        } else{
            System.out.println("Please enter a valid value.");
        }
    }
}
