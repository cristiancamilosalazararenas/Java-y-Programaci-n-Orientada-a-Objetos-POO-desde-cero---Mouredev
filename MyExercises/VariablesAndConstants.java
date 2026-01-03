package MyExercises;

public class VariablesAndConstants {

    public static void main(String [] args){

        // Variables

        // Tipo de dato + nombre de la variable + = + valor + ;
        String name = "Brais";
        System.out.println(name);

        name = "MoureDev";
        System.out.println(name);

        // name = 37; Error (No podemos cambiar el tipo de dato a una variable previamente declarada)

        int age = 37;
        System.out.println(age);

        var email = "mouredev@gmail.com";
        System.out.println(email);

        var year = 2025;
        System.out.println(year);

        // Constantes

        // Modificador: final + tipo de dato + nombre de la constante + = + valor + ;
        final String EMAIL = "mouredev@gmail.com";
        // EMAIL = "brais@gmail.com"; Error (Es constante)
        System.out.println(email);
    }
}
