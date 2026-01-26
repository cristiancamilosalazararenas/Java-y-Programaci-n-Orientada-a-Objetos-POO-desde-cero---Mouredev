package basic.c08_oop.InheritanceExercises;

public class Carro extends Vehiculo{
    // Constructor vacío.
    public Carro(){
        super();
    }

    // Implementando el método abstracto.
    @Override
    public String describe(){
        return """
               A car is a vehicle with four wheels and an engine.
               People use it to travel from one place to another.
               It has seats, windows, doors, and a steering wheel to control it.
               """;
    }
}