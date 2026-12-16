public class Fibbonacci {

    public static void main(String[] args) {

        int a = 0, b = 1, c;
        int n = 10;

        System.out.println("Fibonacci Series:");

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            c = a + b;
            a = b;
            b = c;
        }
    }
}