import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // reading two integer numbers
        //using nextInt() method
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();

        //calculating sum
        int sum = num1 + num2;

        // printing output
        System.out.println("The sum of the two numbers is : " + sum);
    }
}
