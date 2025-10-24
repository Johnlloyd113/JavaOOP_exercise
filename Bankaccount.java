class BankAccount {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;

 
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₱" + amount + " successfully.");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn ₱" + amount + " successfully.");
        } else {
            System.out.println("Insufficient funds or invalid amount!");
        }
    }

 
    public void checkBalance() {
        System.out.println("Current balance: ₱" + balance);
    }

  
    public void displayAccountInfo() {
        System.out.println("\n=== Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₱" + balance);
    }
}


class SavingsAccount extends BankAccount {
    private double interestRate;


    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        System.out.println("Interest of ₱" + interest + " applied at rate " + interestRate + "%.");
    }
   
    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}


public class Bankaccount {
    public static void main(String[] args) {
    
        SavingsAccount account = new SavingsAccount("2025-001", "John Dela Cruz", 5000.00, 3.5);

     
        account.displayAccountInfo();

        account.deposit(1500);
    
        account.withdraw(2000);

      
        account.applyInterest();
   
        account.checkBalance();
    
        account.displayAccountInfo();
    }
}