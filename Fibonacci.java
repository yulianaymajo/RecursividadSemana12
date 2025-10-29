public class Fibonacci {

    public static int fibonacciRecursivo(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
    }

    public static int fibonacciIterativo(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        int anterior = 0;
        int actual = 1;

        for (int i = 2; i <= n; i++) {
            int siguiente = anterior + actual;
            anterior = actual;
            actual = siguiente;
        }
        return actual;
    }

    public static void main(String[] args) {
        int num = 7;

        System.out.println("Recursivo: " + fibonacciRecursivo(num));
        System.out.println("Iterativo: " + fibonacciIterativo(num));
    }
}