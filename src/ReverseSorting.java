import java.util.Arrays;
import java.util.Collections;

public class ReverseSorting {
    public static void main(String[] args){
        Integer[] numbers = {5, 2, 9, 1, 7};

        Arrays.sort(numbers, Collections.reverseOrder());
        System.out.println(Arrays.toString(numbers));
    }
}