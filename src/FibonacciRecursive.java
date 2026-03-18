/*public class FibonacciRecursive {
    static int fib(int n){
        if(n<=1){
            return n;
        }
        return fib(n-1) + fib(n-2);
    }
    public static void main(String[] args){
        int n = 10;
        System.out.println("fib " + n +" "+fib(n));
    }
}*/
public class FibonacciRecursive {
    static int fib(int n){
        if(n<=1){
            return n;
        }
        return fib(n-1) + fib(n-2);
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibo series : ");
        for (int i = 0; i <= n ; i++) {
            System.out.print(fib(i) + " ");
        }
    }
}
