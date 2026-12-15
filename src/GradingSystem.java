import java.util.Scanner;

public class GradingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\n====== STUDENT GRADING SYSTEM ======");

            // 1. Ask for student's name
            System.out.print("Enter student name: ");
            String name = input.nextLine();

            // 2. Ask for student's score
            System.out.print("Enter score: ");
            int score = input.nextInt();

            // 3. Validate the score using if-else
            if (score < 0 || score > 100) {
                System.out.println("Error: Score must be between 0 and 100.");
            } else {
                char grade;

                // 4. Use integer division (score / 10) inside switch
                switch (score / 10) {
                    case 10: // Handles 100
                    case 9:  // Handles 90-99
                    case 8:  // Handles 80-89
                        grade = 'A';
                        break;

                    case 7:  // Handles 70-79
                        grade = 'B';
                        break;

                    case 6:  // Handles 60-69
                        grade = 'C';
                        break;

                    case 5:  // Handles 50-59
                        grade = 'D';
                        break;

                    default: // Handles 0-49 (cases 4, 3, 2, 1, 0)
                        grade = 'F';
                        break;
                }

                // 5. Display results
                System.out.println("\nStudent: " + name);
                System.out.println("Score: " + score);
                System.out.println("Grade: " + grade);
            }

            // 6. Ask to repeat
            System.out.print("\nCalculate another student's grade? (y/n): ");
            choice = input.next().charAt(0);
            input.nextLine(); // Clears the leftover Enter key for the next name

        } while (choice == 'y' || choice == 'Y');

        System.out.println("\nGrading system closed. Goodbye!");
        input.close();
    }
}
