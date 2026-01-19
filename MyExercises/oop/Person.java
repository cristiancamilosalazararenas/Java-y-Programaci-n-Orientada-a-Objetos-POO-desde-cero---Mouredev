package MyExercises.oop;

public class Person {
    // Atributos
    protected String name;
    private int age;
    final private String id;

    // Constructor
    public Person(String name, int age, String id){
        this.name = name;
        this.setAge(age);
        this.id = id;
    }

    // Métodos getters
    public int getAge(){
        return this.age;
    }

    public String getId(){
        return id;
    }

    // Métodos setters
    public void setAge(int age){
        if(age>0){
            this.age = age;
        } else{
            System.out.println("Edad no válida.");
        }
    }

    // Otros métodos
    public void sayHello(){
        System.out.println("Hola, soy " + this.name + " y tengo " + this.age + " años, y mi id es " + this.id);
    }
}