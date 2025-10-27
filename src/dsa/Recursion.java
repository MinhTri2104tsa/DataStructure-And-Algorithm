package src.dsa;

public class Recursion {
    public static int fib(int n) {
        if(n<2) return 1; // base case
        else return fib(n-1) + fib(n-2); //
    }

    public static void main(String[] args) {
        System.out.println(fib(6));
        System.out.println( fib(5));
    }
}

// Bài toán đặc trưng fibonancci
/*
fib = 1 1 2 3 5 8 13 21
fib(2) = fib(1) + fib(0)
fib(n) = fib(n-1) + fib(n-2)
n < 2: fib(n) = 1
n>=2: fib(n) = fib(n-1) + fib(n-2)
 */
