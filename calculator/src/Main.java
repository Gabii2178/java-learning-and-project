import java.util.Scanner;

public class Main {

    public static double addition(double a, double b){
        return a + b;
    }

    public static double Substraction(double a, double b){
        return a - b;
    }

    public static double multiplication(double a, double b){
        return a * b;
    }

    public static double division(double a, double b){
        return a + b;
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        System.out.println("\n -------- Welcome to Java Calculator --------");

        System.out.print("Enter the first number: ");
        double a = input.nextDouble();

        System.out.print("Chose An Operator( +, -, *, / ): ");
        char OP = input.next().charAt(0);

        System.out.print("Enter the second number: ");
        double b = input.nextDouble();

        double result;

        switch (OP) {
            case '+':
                result = addition(a, b);
                System.out.println("sum [" + a + " + " + b + "] = " + result);
                break;
            case '-':
                result = Substraction(a, b);
                System.out.println("subtraction [" + a + " - " + b + "] = " + result);
                break;
            case '*':
                result = multiplication(a, b);
                System.out.println("multiplication [" + a + " * " + b + "] = " + result);
                break;
            case '/':
                if(b == 0){
                    System.out.println("Cannot divide by zero");
                } else {
                    result = division(a, b);
                    System.out.println("division [" + a + " / " + b + "] = " + result);
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
        input.close();
    }
}