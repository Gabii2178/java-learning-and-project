import java.util.ArrayList;
import java.util.Scanner;

class BankAccount{
    //
    private String accountName;
    private double balance;
    private ArrayList<String> transactions;

    // constructors to automatically create accounts
    public BankAccount(String accountName, double balance){
        this.accountName = accountName;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public String getAccountName(){
        return accountName;
    }

    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            transactions.add("Deposit: " + amount + "FCFA");
            System.out.println("\n Deposit Successful !");
            System.out.println("Your new Account Balance is : " + balance + "FCFA");
        } else {
            System.out.println("invalid deposit amount");
        }
    }

    public void withdraw(double amount){
        if(amount <= 0){
            System.out.println("invalid withdrawal amount");
        } else if(amount > balance){
            System.out.println("Insufficient funds! Please deposit money to you account");
        }else {
            balance -= amount;
            transactions.add("Withdraw: -" + amount + "FCFA");
            System.out.println("\n Withdraw Successful !");
            System.out.println("Your new Account Balance is : " + balance + "FCFA");
        }
    }

    public void transferMoney(double amount){
        if(amount <= 0){
            System.out.println("Amount must be greater than zero");
        } else if(amount > balance){
            System.out.println("Insufficient funds! Please deposit money to you account");
        } else {
            balance -= amount;
            transactions.add("Transfer: -" + amount + "FCFA");
            System.out.println("\n Transfer Successful !");
            System.out.println("Your new Account Balance is : " + balance + "FCFA");
        }
    }

    public void printTransactionHistory(){
        System.out.println("\n ======= Transaction History =======");
        if(transactions.isEmpty()){
            System.out.println("No transactions found");
        } else {
            for (String transaction:transactions){
                System.out.println(transaction);
            }
        }
        System.out.println("--------------------------------");
        System.out.println("Current Balance is: " + balance + " FCFA");
    }
}