package basic.c08_oop.InheritanceExercises;

public class Account {
    // Atributos.
    private String username;
    private double balance;

    // Constructor.
    public Account(String username, double balance){
        this.username = username;
        this.balance = balance;
    }

    // Métodos getters y setters.
    public String getUsername(){
        return this.username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public double getBalance(){
        return this.balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    // Otros métodos.
    public String deposit(double amount){
        if(amount > 0){
            this.setBalance(this.balance + amount);
            return "The $" + amount + " was successfully deposited.\nCurrent balance: " + this.balance + ".";
        } else{
            return "Please enter a valid amount.";
        }
    }

    public String withdraw(double amount){
        if(amount > 0 && (this.balance - amount) > 0){
            this.setBalance(this.balance - amount);
            return "The $" + amount + " was successfully withdrawn.\nCurrent balance: " + this.balance + ".";
        } else{
            return "Please enter a valid amount.";
        }
    }
}