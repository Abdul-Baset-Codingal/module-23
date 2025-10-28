public class ControlAndArray {
    public static void main(String[] args) {
        int[] numbers = {10, 15, 20, 25, 30};

        System.out.println("Even numbers are:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }
    }
}
