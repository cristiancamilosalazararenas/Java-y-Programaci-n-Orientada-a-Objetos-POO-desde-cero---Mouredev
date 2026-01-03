package MyExercises;

import java.util.ArrayList;

public class Functions {
    // Función main que recibe como parámetro un Array de String llamado args
    public static void main(String[] args) {

        // Funciones
        System.out.println("--- Funciones sin parámetros ni retornos ---");
        for (int i = 0; i < 5; i++){
            sendEmail();
        }

        sendEmail();

        System.out.println("\n--- Funciones con parámetros / sobrecarga ---");
        sendEmailToUser("brais@gmail.com");
        sendEmailToUser("brais@gmail.com", "Brais");

        ArrayList<String> users = new ArrayList<>();
        users.add("brais@gmail.com");
        users.add("moure@gmail.com");
        sendEmailToUser(users);

        System.out.println("\n--- Funciones con retorno ---");
        var state = sendEmailWithState("brais@gmail.com");
        System.out.println(state);
        System.out.println(sendEmailWithState(""));
    }

    // === Función sin parámetros ni retorno ===

    // Modificador + tipo de dato (retorno) o void (no retorno) + nombre función
    // + (parámetro1, parámetro2, ...) + {bloque de código}
    // En una función estática (función main) solo puedo llamar otras funciones estáticas
    public static void sendEmail(){
        System.out.println("Se envía el email");
    }

    // === Función con parámetros sin retorno ===

    public static void sendEmailToUser(String email){
        System.out.println("Se envía el email a " + email);
    }

    // === Sobrecarga de funciones ===
    // Reutilizo el mismo nombre (Función), lo sobrecargo, pero con un comportamiento diferente

    public static void sendEmailToUser(String email, String name){
        System.out.println("Se envía el email a " + name + "(" + email + ")");
    }

    public static void sendEmailToUser(ArrayList<String> emails){
        for (String email: emails){
            sendEmailToUser(email);
        }
    }

    // === Función con retorno y parámetros ===
    // La sobrecarga solo funciona cuando cambia la cantidad o tipos de parámetros
    // de una función, no funciona al cambiar el tipo de retorno *IMPORTANTE*
    public static boolean sendEmailWithState(String email){
        if(email.isEmpty()){
            return false; // Cuando se retorna algo, se finaliza la función
        }
        System.out.println("Se envía el email a " + email);
        return true;
    }
}
