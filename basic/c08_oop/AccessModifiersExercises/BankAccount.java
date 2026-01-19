package basic.c08_oop.AccessModifiersExercises;

public class BankAccount {

    // Atributos
    private String username;
    private double balance;

    // Constructor
    public BankAccount(String username){
        this.username = username;
    }

    // Métodos getters y setters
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

    // Otros métodos
    public void deposit(double amount){
        if(amount>0){
            this.setBalance(this.balance+amount);
        } else{
            System.out.println("Please enter a valid value.");
        }
    }

    public void withdraw(double amount){
        if(amount>0){
            if(amount<=this.balance){
                this.setBalance(this.balance-amount);
            }
            else{
                System.out.println("Please enter a valid value.");
            }
        } else{
            System.out.println("Please enter a valid value.");
        }
    }
}
