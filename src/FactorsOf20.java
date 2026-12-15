public class FactorsOf20 {
    public static void main(String[] args) {
        int number = 20;
        System.out.print("Factors of 20 are: ");

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
