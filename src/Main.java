public class Main {
    public static void main(String[] args) {
        int a = 8;
        int b = 3;
        int result;

        if (a % 2 == 0) {
            result = a * b;
        } else {
            result = a + b;
        }

        System.out.println("Result: " + result);
    }
}
