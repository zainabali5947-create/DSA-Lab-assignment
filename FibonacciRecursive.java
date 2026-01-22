public class FibonacciRecursive {
    static int fibonacci(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args) {
        int position = 6;
        int result = fibonacci(position);
        System.out.println("Fibonacci number at position " + position + " is: " + result);
    }
}
