package basic.c08_oop.AccessModifiersExercises;

public class Car {

    // Atributos.
    private int speed;

    // Constructor.
    public Car(){

    }

    // Método getter
    public int getSpeed(){
        return this.speed;
    }

    // Otros métodos
    public String accelerate(int amount){
        if(amount > 0 && (this.speed + amount) <= 120){
            this.speed += amount;
            return "The speed of the car is now " + this.speed + " km/h.";
        } else{
            return "The car cannot exceed 120 km/h.";
        }
    }

    public String brake(int amount){
        if(amount > 0 && (this.speed - amount) >= 0){
            this.speed -= amount;
            return "The speed of the car is now " + this.speed + " km/h.";
        } else{
            return "Speed cannot be lower than 0 km/h.";
        }
    }
}