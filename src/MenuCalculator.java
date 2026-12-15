import java.util.Scanner;

public class MenuCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0; // Initialize to 0 so 'continue' works safely

        do {
            // 1. Display the menu
            System.out.println("\n====== JAVA CALCULATOR ======");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Percentage");
            System.out.println("6. Power");
            System.out.println("7. Exit");
            System.out.print("\nChoose an option: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.next();
                continue;
            }
            choice = input.nextInt();

            // 2. Exit immediately if user picks 7 (no need to ask for numbers)
            if (choice == 7) {
                System.out.println("Exiting calculator. Goodbye!");
                break;
            }

            // 3. Check for valid menu options before asking for numbers
            if (choice < 1 || choice > 7) {
                System.out.println("Invalid option! Please choose between 1 and 7.");
                continue;
            }

            // 4. Ask for the two numbers
            System.out.print("Enter the first number: ");
            double num1 = input.nextDouble();

            System.out.print("Enter the second number: ");
            double num2 = input.nextDouble();

            double results;

            // 5. Switch on the integer choice
            switch (choice) {
                case 1:
                    results = num1 + num2;
                    System.out.println("Result: " + results);
                    break;

                case 2:
                    results = num1 - num2;
                    System.out.println("Result: " + results);
                    break;

                case 3:
                    results = num1 * num2;
                    System.out.println("Result: " + results);
                    break;

                case 4:
                    if (num2 != 0) {
                        results = num1 / num2;
                        System.out.println("Result: " + results);
                    } else {
                        System.out.println("Error: cannot divide by zero.");
                    }
                    break;

                case 5:
                    if (num2 != 0) {
                        results = (num1 / num2) * 100;
                        System.out.println("Result: " + results + "%");
                    } else {
                        System.out.println("Error: cannot divide by zero.");
                    }
                    break;

                case 6:
                    results = Math.pow(num1, num2);
                    System.out.println("Result: " + results);
                    break;
            }

        } while (choice != 7); // Added the missing 'while' condition

        input.close();
    }
}
