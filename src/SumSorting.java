import java.util.Arrays;

public class SumSorting {
    public static void main(String[] args) {
        int[] numbers = {15, 4, 20, 8, 12};
        int sum = 0;

        // calculating the sum of the array
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // arranging array in ascending order
        Arrays.sort(numbers);

        System.out.println("Sum is: " + sum);
        System.out.println("Ordered numbers are: " + Arrays.toString(numbers));

    }
}