package basic.c08_oop.ClassesExercises;

public class Rectangle {

    // Atributos
    double base;
    double height;

    // Constructor
    public Rectangle(double base, double height){
        this.base = base;
        this.height = height;
    }

    // Métodos
    public double calculateArea(){
        return this.base * this.height;
    }

    public double calculatePerimeter(){
        return 2 * (this.base + this.height);
    }
}
