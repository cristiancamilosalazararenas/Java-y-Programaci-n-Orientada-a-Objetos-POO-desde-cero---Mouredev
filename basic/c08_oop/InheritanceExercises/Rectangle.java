package basic.c08_oop.InheritanceExercises;

public class Rectangle extends Shape{
    // Atributos.
    private double width;
    private double height;

    // Constructor.
    public Rectangle (double width, double height){
        super();
        this.width = width;
        this.height = height;
    }

    // Métodos getters y setters.
    public double getWidth(){
        return width;
    }

    public void setWidth(double width){
        this.width = width;
    }

    public double getHeight(){
        return this.height;
    }

    public void setHeight(double height){
        this.height = height;
    }

    // Implementación del método abstracto.
    @Override
    public double calculateArea(){
        return this.width * this.height;
    }
}