public class primeNumber {
    public static void main(String[] args) {
        System.out.print("Prime numbers up to 20: ");

        // Check every number from 2 to 20
        for (int num = 2; num <= 20; num++) {
            boolean isPrime = true;

            // Try dividing 'num' by smaller numbers
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    isPrime = false; // Found another divisor, so not prime
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }
    }
}

