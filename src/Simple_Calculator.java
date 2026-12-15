import java.util.Scanner;

public class Simple_Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double num1, num2, result;
        char operator;

        //taking input
        System.out.println("Enter the first number: ");
        num1 = input.nextDouble();

        //taking operator
        System.out.println("Enter the operator(+, -, *, /): ");
        operator = input.next().charAt(0);

        System.out.println("Enter the second number: ");
        num2 = input.nextDouble();

        //performing calculations
        if (operator == '+') {
            result = num1 + num2;
            System.out.println("Result = " + result);
        } else if (operator == '-') {
            result = num1 - num2;
            System.out.println("Result = " + result);
        } else if (operator == '*') {
            result = num1 * num2;
            System.out.println("Result = " + result);
        } else if (operator == '/'){
            if (num2 != 0) {
                result = num1 / num2;
                System.out.println("Result = " + result);
            } else {
                System.out.println("Error: Division by zero is not allowed");
            }
        }else{
            System.out.println("Invalid operator");
        }
        input.close();
    }
}
