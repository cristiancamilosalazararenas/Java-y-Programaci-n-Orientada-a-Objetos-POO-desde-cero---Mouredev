package basic.c08_oop.ClassesExercises;

public class BankAccount {
    // Atributos
    double balance;

    // Constructor
    public BankAccount (double balance){
        this.balance = balance;
    }

    // Metodo
    public void deposit(double amount){
        this.balance += amount;
    }
}
