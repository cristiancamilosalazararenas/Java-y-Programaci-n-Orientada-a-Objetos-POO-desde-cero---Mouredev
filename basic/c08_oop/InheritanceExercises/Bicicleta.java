package basic.c08_oop.InheritanceExercises;

public class Bicicleta extends Vehiculo{
    // Constructor vacío.
    public Bicicleta(){
        super();
    }

    // Implementando el método abstracto.
    @Override
    public String describe(){
        return """
                A bicycle is a vehicle with two wheels and pedals.
                People use it to travel by pushing the pedals with their feet.
                It has a seat, handlebars to steer, and brakes to stop.
                """;
    }
}