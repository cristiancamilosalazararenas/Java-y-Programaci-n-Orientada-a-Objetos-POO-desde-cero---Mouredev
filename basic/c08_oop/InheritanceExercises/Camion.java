package basic.c08_oop.InheritanceExercises;

public class Camion extends Vehiculo{
    // Constructor vacío.
    public Camion(){
        super();
    }

    // Implementando el método abstracto.
    @Override
    public String describe(){
        return """
                A truck is a large vehicle with four or more wheels and a powerful engine.
                People use it to transport heavy goods and cargo.
                It has a cab for the driver and a big cargo area in the back.
                """;
    }
}