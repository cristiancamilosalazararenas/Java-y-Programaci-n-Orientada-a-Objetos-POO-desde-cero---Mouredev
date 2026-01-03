package MyExercises;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Loops {
    public static void main (String[] args){

        // Loops

        // - for controlado por contador
        /* for (def. contador | crit. para ejecutar | variar cont.)
        { bloque de código a ejecutar} */
        for (int i = 0; i < 5; i++){
            System.out.println("Hola, Java!");
        }

        // Forma de recorrer un array
        System.out.println("--for clásico--");
        String [] names = {"Brais", "Moure", "mouredev"};

        for (int i = 0; i < names.length; i ++){
            System.out.println(names[i]);
        }

        // for-each (bucle ideal para recorrer arrays, listas, HashSets y HashMaps)
        System.out.println("--forEach en array--");
        for (String name: names){
            System.out.println(name);
        }

        System.out.println("--forEach en HashSet--");
        HashSet<Integer> numbers = new HashSet<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        for (Integer number: numbers){
            System.out.println(number);
        }

        System.out.println("--forEach en HashMap--");
        HashMap<String, String> emails = new HashMap<>();
        emails.put("Brais", "brais@gmail.com");
        emails.put("Moure", "moure@gmail.com");
        emails.put("MoureDev", "mouredev@gmail.com");

        for (Map.Entry<String, String> email: emails.entrySet()){
            System.out.println(email.getKey());
            System.out.println(email.getValue());
        }

        // While
        System.out.println("\n--Primer while--");
        int index = 0;
        while(index < 5){
            System.out.println("Hola, Java!");
            index++;
        }

        System.out.println("\n--Segundo while--");
        index = 0;
        while(index < names.length){
            System.out.println(names[index]);
            index++;
        }

        System.out.println("\n--Tercer while--");
        index = 0;
        boolean find = false;
        while(!find){
            System.out.println(names[index]);
            if(names[index].equals("Moure")){
                find = true;
            }
            index++;
        }

        // do-while (Se ejecuta como mínimo una vez)
        System.out.println("\n--Primer do-while--");
        index = 0;
        do{
            System.out.println("Hola, Java!");
            index++;
        } while(index < 0);

        // Control de bucles

        // break
        System.out.println("\n--Break--");
        for(String name : names){
            if(name.equals("Moure")){
                break;
            }
            System.out.println(name);
        }

        // continue
        System.out.println("\n--Continue--");
        for(int i = 0; i < 5; i++){
            if(i == 3){
                continue; // Ignora lo que continue y empieza otra iteración
            }
            System.out.println(i);
        }
    }
}