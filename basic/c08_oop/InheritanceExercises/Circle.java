package basic.c08_oop.InheritanceExercises;

public class Circle extends Shape{
    // Atributos.
    private double radius;

    // Constructor.
    public Circle (double radius){
        super();
        this.radius = radius;
    }

    // Métodos getters y setters.
    public double getRadius(){
        return this.radius;
    }

    public void setRadius(double radius){
        this.radius = radius;
    }

    // Implementación del método abstracto.
    @Override
    public double calculateArea(){
        return Math.PI * (this.radius*this.radius);
    }
}