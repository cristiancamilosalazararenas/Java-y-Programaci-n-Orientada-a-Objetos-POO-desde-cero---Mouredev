package basic.c08_oop.AccessModifiersExercises;

public class User {

    // Atributos.
    private String username;
    private String password;

    // Constructor vacío.
    public User(){

    }

    // Métodos getters y setters según el contexto.
    public String getUsername(){
        return this.username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public void setPassword(String password){
        this.password = password;
    }

    // Otros métodos
    public void checkPassword(String inputPassword){
        if(inputPassword.equals(this.password)){
            System.out.println("You have successfully logged in.\n");
        } else{
            System.out.println("Invalid password.\n");
        }
    }
}