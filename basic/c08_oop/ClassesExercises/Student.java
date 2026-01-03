package basic.c08_oop.ClassesExercises;

public class Student {
    // Atributos
    int score;

    // Constructor
    public Student (int score){
        this.score = score;
    }

    // Metodo
    public void passed(){
        if(this.score >= 60){
            System.out.println("The student passed the test.");
        }
        else{
            System.out.println("The student failed the test.");
        }
    }
}
