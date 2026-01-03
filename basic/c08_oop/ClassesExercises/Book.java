package basic.c08_oop.ClassesExercises;

public class Book {
    // Atributos
    String title;
    String author;

    // Constructores (aplicamos sobrecarga)
    public Book(){
    }

    public Book(String title, String author){
        this.title = title;
        this.author = author;
    }
}
