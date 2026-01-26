package basic.c08_oop.InheritanceExercises;

public class Student extends Person {
    // Atributos.
    private double grade;

    // Constructor.
    public Student(String name, int age, double grade){
       super(name, age);
       this.grade = grade;
    }

    // Otros métodos.
    public String study(){
        return this.getName() + " is " + this.getAge() + " years old, got a grade of "+ this.grade + ", and is currently studying.";
    }
}
