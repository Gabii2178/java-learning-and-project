public class WhileLoop {
    public static void main(String[] args){
        int x = 10;
        int count = 0;

        while (x <= 20){
            System.out.print("The value of For x: " + x);
            x++;
            System.out.print("\n");

            if(x % 2 == 0){
                count++;
            }
        }
        System.out.print("there are " + count + " even number: ");
    }
}
