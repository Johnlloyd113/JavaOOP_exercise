import java.util.ArrayList;
import java.util.Scanner;


class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;


    public Account(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

  
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

 
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(" Deposit successful! New balance: ₱" + balance);
        } else {
            System.out.println(" Invalid deposit amount.");
        }
    }

 
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(" Withdrawal successful! New balance: ₱" + balance);
        } else {
            System.out.println("Invalid or insufficient balance.");
        }
    }


    public void displayInfo() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₱" + balance);
    }
}


public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();


    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println(" Account added for " + account.getAccountHolder());
    }


    public void removeAccount(String accountNumber) {
        Account accountToRemove = null;
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                accountToRemove = acc;
                break;
            }
        }
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            System.out.println(" Account removed: " + accountNumber);
        } else {
            System.out.println("Account not found.");
        }
    }

    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

  
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println(" No accounts available.");
        } else {
            System.out.println("\n=== All Bank Accounts ===");
            for (Account acc : accounts) {
                acc.displayInfo();
            }
        }
    }

  
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Add Account");
            System.out.println("2. Remove Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNum = input.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String holder = input.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = input.nextDouble();

                    Account newAccount = new Account(accNum, holder, balance);
                    bank.addAccount(newAccount);
                    break;

                case 2:
                    System.out.print("Enter Account Number to Remove: ");
                    String removeNum = input.nextLine();
                    bank.removeAccount(removeNum);
                    break;

                case 3:
                    System.out.print("Enter Account Number to Deposit: ");
                    String depositNum = input.nextLine();
                    Account depositAcc = bank.findAccount(depositNum);
                    if (depositAcc != null) {
                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = input.nextDouble();
                        depositAcc.deposit(depositAmount);
                    } else {
                        System.out.println(" Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number to Withdraw: ");
                    String withdrawNum = input.nextLine();
                    Account withdrawAcc = bank.findAccount(withdrawNum);
                    if (withdrawAcc != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = input.nextDouble();
                        withdrawAcc.withdraw(withdrawAmount);
                    } else {
                        System.out.println(" Account not found.");
                    }
                    break;

                case 5:
                    bank.displayAllAccounts();
                    break;

                case 6:
                    System.out.println("Thank you for using the bank system!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
