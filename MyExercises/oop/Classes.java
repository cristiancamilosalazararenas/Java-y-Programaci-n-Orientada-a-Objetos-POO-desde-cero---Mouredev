package MyExercises.oop;

public class Classes {

    public static void main(String[] args) {
        var person = new Person("Cristian", -25, "123456789A");
        person.sayHello();
        person.name = "Cristian Salazar";
        System.out.println(person.name);
        System.out.println(person.getId());
        person.setAge(25);
        System.out.println(person.getAge());
        var person2 = new Person("MoureDev",18, "123456789B");
        person2.sayHello();
    }
}