public class ArrayMinMax {
    public static void main(String[] args) {
        int[] numbers = {15, 4, 20, 8, 12};

        int min = numbers[0]; //initialising the first number in the array to be the minimum number
        int max = numbers[0]; //initialising the first number in the array to be the maximum  number

        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] < min){
                min = numbers[i]; //found the new smallest number
            }

            if(numbers[i] > max){
                max = numbers[i]; //found the new biggest number
            }
        }

        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }
}
