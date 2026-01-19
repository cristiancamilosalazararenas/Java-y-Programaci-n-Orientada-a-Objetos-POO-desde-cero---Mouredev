package basic.c08_oop.AccessModifiersExercises;

public class Student {

    // Atributos.
    private String name;
    private double grade;

    // Constructor.
    public Student(){

    }

    // Métodos getters y setters.
    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getGrade(){
        return this.grade;
    }

    public void setGrade(double grade){
        this.grade = grade;
    }

    // Otros métodos.
    public boolean isPassed(){
        return this.grade >= 60;
    }

    public String answer(){
        if (this.isPassed()){
            return "passed the test.\n";
        } else{
            return "failed the test.\n";
        }
    }
}