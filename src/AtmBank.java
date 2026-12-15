import java.util.ArrayList;
import java.util.Scanner;

public class AtmBank {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int choice = 0;

        String accountName = " ";
        double balance = 0;

        double amount = 0;

        boolean accountCreated = false;


        ArrayList<String> transactions = new ArrayList<>();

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

            // we are checking for input data type
            if(!input.hasNextInt()){
                System.out.println("Error: Please Enter A Valid Choice.");
                input.next();
                continue;
            }
            choice = input.nextInt();

            //Exit immediately if user picks 7 (no need to ask for numbers)
            if(choice == 7){
                System.out.println("Exiting Atm: Goodbye");
                break;
            }

            // Check for valid menu options before asking for numbers
            if(choice < 1 || choice > 7){
                System.out.println("Invalid Option: Please Enter Valid Choice.");
                continue;
            }

            switch(choice){
                // Creating account
                case 1:
                    if(!accountCreated){
                        System.out.print("Enter Your Full Name: ");
                        input.nextLine();
                        accountName = input.nextLine();

                        if(accountName.trim().isEmpty()){
                            System.out.println("Account Name Cannot Be Empty: ");
                        }else {
                            accountCreated = true;
                            System.out.print("\nAccount Created Successfully !");
                            System.out.println("\nWELCOME " + accountName + " To Your Java Atm Bank");

                        }

                    } else {
                        System.out.print("You already have an account !");
                    }
                    break;

                case 2:
                    if(accountCreated){
                        System.out.println("Account Holder: " + accountName);
                        System.out.println("Your Current Account Balance is : " + balance + " FCFA");
                    } else {
                        System.out.print("Please Create An Account First !");
                    }
                    break;
                    // deposit
                case 3:
                    if(accountCreated){
                        System.out.println("Enter amount to deposit: ");
                        amount = input.nextDouble();

                        if (amount > 0){
                            balance += amount;

                            transactions.add("Deposit: +" + amount + " FCFA");

                            System.out.println("\nDeposit Successful ");
                            System.out.println("\nYour New Account Balance is : " + balance + " FCFA");
                        } else {
                            System.out.println("invalid Deposit amount !");
                        }

                    } else {
                        System.out.print("Please Create An Account First !");
                    }
                    break;
                    // withdrawal
                case 4:
                    if(accountCreated){
                        System.out.println("Enter Withdrawal Amount: ");
                        amount = input.nextDouble();

                        if (amount > 0 && amount <= balance){
                            balance -= amount;

                            transactions.add("Withdraw: -" + amount + " FCFA");

                            System.out.println("Withdraw Successful ");
                            System.out.println("Your New Account Balance is : " + balance + " FCFA");
                        } else {
                            System.out.println("insufficient funds ! please deposit money to your account");
                        }
                    } else {
                        System.out.print("Please Create An Account First !");
                    }
                    break;
                    //transfer
                case 5:
                    if(accountCreated){
                        System.out.println("Enter amount to be transfer: ");
                        amount = input.nextDouble();

                        if (amount <= 0) {
                            System.out.println("Amount must be greater than zero!");
                        } else if (amount > balance) {
                            System.out.println("Insufficient funds!");
                        } else {
                            balance -= amount;
                            transactions.add("Transfer: -" + amount + " FCFA");

                            System.out.println("Transfer successful!");
                            System.out.println("Your New Balance is : " +  balance + " FCFA");
                        }

                    } else {
                        System.out.print("Please Create An Account First !");
                    }
                    break;
                case 6:
                    if (accountCreated) {
                        System.out.println("\n====== TRANSACTION HISTORY ======");

                        if (transactions.isEmpty()) {
                            System.out.println("No transactions yet.");
                        } else {
                            for (String transaction : transactions) {
                                System.out.println(transaction);
                            }
                        }

                        System.out.println("--------------------------------");
                        System.out.println("Current Balance is: " + balance + " FCFA");

                    } else {
                        System.out.println("Please create an account first!");
                    }
                    break;

                default:
                    System.out.println("Invalid Choice. Please Enter Valid Choice.");
            }

        } while (choice != 7);

        input.close();
    }
}