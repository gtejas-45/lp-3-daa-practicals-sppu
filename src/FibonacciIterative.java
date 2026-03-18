/*public class FibonacciIterative {
    static int fib(int n){
        if (n <= 1){
            return n;
        }
        int a = 0,b=1,c=0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static void main(String[] args) {
        int n= 10;
        System.out.println(fib(n));
    }
} */
public class FibonacciIterative {
    public static void main(String[] args) {
        int n = 2;
        int a = 0,b=1,c;
        System.out.print("fibonacci : " + a + " " + b + " ");

        for (int i = 2; i <= n ; i++) {
            c = a + b;
            System.out.print( " " + c + " ");
            a = b;
            b = c;

        }
    }
}
