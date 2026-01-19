package basic.c08_oop.AccessModifiersExercises;

public class Rectangle {

    // Atributos.
    private double width;
    private double height;

    // Constructor.
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Métodos getters y setters.
    public double getWidth() {
        return this.width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return this.height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Otros métodos.
    public double calculaArea (){
        return this.width * this.height;
    }
}