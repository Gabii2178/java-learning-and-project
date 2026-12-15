import java.util.Scanner;

class ATMMenu {

    private Scanner input;

    public ATMMenu(Scanner input) {
        this.input=input;
    }

    public int displayMenu() {

        System.out.println("\n======= JAVA ATM BANK =======");
        System.out.println("1. Create Account");
        System.out.println("2. Check Balance");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Transfer Money");
        System.out.println("6. Transaction History");
        System.out.println("7. Exit");

        System.out.print("Enter your choice: ");

        return input.nextInt();
    }
}