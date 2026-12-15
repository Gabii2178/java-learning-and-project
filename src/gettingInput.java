import java.util.Scanner;

public class gettingInput {
    public static void main(String [] args){
        // Creating Scanner Object
        Scanner input = new Scanner(System.in);

        // output
        System.out.print("Enter a floating point value please ! \n");

        //wait for user to enter something
        double value = input.nextDouble();

        // tell the user what was entered
        System.out.print("You Entered: " + value);
    }
}
