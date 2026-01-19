package basic.c08_oop.AccessModifiersExercises;

public class Book {

    // Atributos.
    final private String title;
    final private String author;

    // Constructor.
    public Book(String title, String author){
        this.title = title;
        this.author = author;
    }

    // Métodos getters y setters según el contexto.
    public String getTitle(){
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }
}
