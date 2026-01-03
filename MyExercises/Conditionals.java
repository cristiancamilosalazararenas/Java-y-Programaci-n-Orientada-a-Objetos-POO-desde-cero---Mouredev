package MyExercises;

public class Conditionals {
    public static void main(String [] args){

        // Condicionales

        var age = 18;

        System.out.println(age >= 18);

        if(age > 18){
            System.out.println("The user is of legal age.");
        } else if (age == 18){
            System.out.println("The user has just turned 18 years old.");
        } else {
            System.out.println("The user isn't of legal age.");
        }

        // switch
        var day = 5;

        switch (day){
            case 1:
                System.out.println("Monday");
                break; // Rompe con el ciclo de ejecución
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("It's not Monday, Tuesday or Wednesday");
                // No es necesario usar break porque es la última
                // instrucción del bloque de código
        }
    }
}