package basic.c08_oop.AccessModifiersExercises;

public class Temperature {

    // Atributo
    private double celsius;

    // Constructor vacío
    public Temperature(){

    }

    // Métodos getters y setters
    public double getCelsius(){
        return this.celsius;
    }

    public void setCelsius(double celsius){
        if(-100 <= celsius && celsius <= 100){
            this.celsius = celsius;
        } else{
            System.out.println("Please enter a valid value.");
        }
    }
}
