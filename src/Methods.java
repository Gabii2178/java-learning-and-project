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

public class Methods {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;

        BankAccount account = null;

        do {
            System.out.println("\n======= WELCOME TO JAVA ATM BANK =======");
            System.out.println("1. Create account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. Check Transaction History");
            System.out.println("7. Exit");
            System.out.print("\nEnter your choice: ");

            if(!input.hasNextInt()){
                System.out.println("Invalid type of information or choice");
                input.next();
                continue;
            }
            choice = input.nextInt();

            if (choice == 7) {
                System.out.println("Exiting Atm: Goodbye");
                break;
            }

            if (choice < 1 || choice > 7) {
                System.out.println("Invalid Option: Please Enter Valid Choice.");
                continue;
            }

            // Guard clause: prevents running options 2-6 if no account object exists yet
            if (choice != 1 && account == null) {
                System.out.println("Please Create An Account First!");
                continue;
            }

            switch (choice) {
                case 1:
                    if(account == null){
                        System.out.println("Enter your full name");
                        input.nextLine();
                        String name = input.nextLine();

                        if(name.trim().isEmpty()){
                            System.out.println("Account Name Cannot Be Empty");
                        } else {
                            account = new  BankAccount(name, 0.0);
                            System.out.println("\nAccount Created Successfully!");
                            System.out.println("WELCOME " + account.getAccountName() + " To Your Java Atm Bank");
                        }
                    }else {
                        System.out.println("You already have an account!");
                    }
                    break;
                case 2:
                    System.out.println("Account Holder: " + account.getAccountName());
                    System.out.println("Your Current Account Balance is: " + account.getBalance() + " FCFA");
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    if (input.hasNextDouble()) {
                        account.deposit(input.nextDouble());
                    } else {
                        System.out.println("Invalid input. Please enter a number.");
                        input.next();
                    }
                    break;

                case 4:
                    System.out.print("Enter Withdrawal Amount: ");
                    if (input.hasNextDouble()) {
                        account.withdraw(input.nextDouble());
                    } else {
                        System.out.println("Invalid input. Please enter a number.");
                        input.next();
                    }
                    break;

                case 5:
                    System.out.print("Enter amount to transfer: ");
                    if (input.hasNextDouble()) {
                        account.transferMoney(input.nextDouble());
                    } else {
                        System.out.println("Invalid input. Please enter a number.");
                        input.next();
                    }
                    break;

                case 6:
                    account.printTransactionHistory();
                    break;
            }


        } while (choice != 7);

        input.close();
    }
}
