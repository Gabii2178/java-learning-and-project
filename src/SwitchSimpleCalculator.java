import java.util.Scanner;

public class SwitchSimpleCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice; // 1. Variable to store user's decision to continue

        // 2. Start the do-while loop
        do {
            System.out.print("Enter the first number: ");
            double num1 = input.nextDouble();

            System.out.print("Choose an operator (+, -, *, /, %, ^): ");
            char operator = input.next().charAt(0);

            System.out.print("Enter the second number: ");
            double num2 = input.nextDouble();

            double results;

            switch (operator) {
                case '+':
                    results = num1 + num2;
                    System.out.println("Result: " + results);
                    break;

                case '-':
                    results = num1 - num2;
                    System.out.println("Result: " + results);
                    break;

                case '*':
                    results = num1 * num2;
                    System.out.println("Result: " + results);
                    break;

                case '/':
                    if (num2 != 0) {
                        results = num1 / num2;
                        System.out.println("Result: " + results);
                    } else {
                        System.out.println("Error: cannot be divided by zero");
                    }
                    break;

                case '%':
                    if (num2 != 0) {
                        results = (num1 / num2) * 100;
                        System.out.println("Result: " + results + "%");
                    } else {
                        System.out.println("Error: cannot be divided by zero");
                    }
                    break;

                case '^':
                    results = Math.pow(num1, num2);
                    System.out.println("Result: " + results);
                    break;

                default:
                    System.out.println("Invalid Operator!");
            }

            // 3. Ask the user if they want to perform another calculation
            System.out.print("\nDo you want to perform another calculation? (y/n): ");
            choice = input.next().charAt(0);
            System.out.println(); // Adds a blank line for readability

        } while (choice == 'y' || choice == 'Y'); // 4. Repeat if user enters y or Y

        System.out.println("Calculator closed. Goodbye!");
        input.close(); // 5. Keep input.close() OUTSIDE the loop
    }
}
