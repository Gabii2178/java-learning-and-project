public class OddEven {
    public static void main(String[] args) {
        int[] numbers = {15, 4, 20, 8, 12, 7};

        System.out.println("======= Even numbers =======");
        for (int num : numbers) {
            if(num % 2 == 0) {
                System.out.print(num + " ");
            }
        }

        System.out.print("\n");

        System.out.println("====== Odd numbers =======");
        for (int num : numbers) {
            if(num % 2 != 0) {
                System.out.print(num + " ");
            }
        }
    }
}
