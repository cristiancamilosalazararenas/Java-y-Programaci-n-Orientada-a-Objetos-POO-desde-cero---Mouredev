package MyExercises.oop;

public class Inheritance {

    public static void main(String[] args) {
        // Superclase (Clase padre)
        var animal = new Animal("Mi animal");
        animal.eat();

        var dog = new Dog("Mou", 3);
        dog.eat();

        var cat = new Cat("Cou");
        cat.eat();

        var bird = new Bird("Bou");
        bird.eat();
        bird.fly();
    }

    public static class Animal{
        String name;

        public Animal(String name){
            this.name = name;
        }

        // Otros métodos
        public void eat(){
            System.out.println("El animal con nombre " + name + " está comiendo.");
        }
    }

    public static class Dog extends Animal {

        int age;

        public Dog(String name, int age) {
            super(name);
            this.age = age;
        }

        // La anotación específica que estamos sobreescribiendo el método.
        @Override
        public void eat() {
            System.out.println("El perro con nombre " + name + " está comiendo.");
        }
    }

    public static class Cat extends Animal {

        public Cat(String name) {
            super(name);
        }
    }

    public static class Bird extends Animal {

        public Bird(String name) {
            super(name);
        }

        public void fly(){
            System.out.println("Está volando.");
        }
    }
}
