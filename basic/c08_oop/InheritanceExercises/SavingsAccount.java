package basic.c08_oop.InheritanceExercises;

public class SavingsAccount extends Account{
    // Atributos.
    private double interestRate;

    // Constructor.
    public SavingsAccount(String username, double balance, double interestRate){
        super(username, balance);
        this.interestRate = interestRate;
        System.out.println("Your savings account was successfully created!");
    }

    // Métodos getters y setters.
    public double getInterestRate(){
        return this.interestRate;
    }

    public void setInterestRate(double interestRate){
        this.interestRate = interestRate;
    }

    // Otros métodos.
    public String addInterest(){
        double interest = ((this.getBalance() * this.interestRate) / 100);
        this.setBalance(this.getBalance()+interest);
        return "Your new current balance is: $" + this.getBalance() + ".";
    }
}