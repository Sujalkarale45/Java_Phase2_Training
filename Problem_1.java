package advancejava;
import java.util.Arrays;
import java.util.Scanner;
// edge case : An edge case is a special or extreme input that may break your program if not handled properly
// base case : A base case is the condition where recursion stops.
public class Problem_1 {
	// Fibonacci Series -> 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55 
	static long fib(int n, long dp[]) {

        if(n <= 1)
            return n;

        if(dp[n] != -1)
            return dp[n];

        dp[n] = fib(n-1, dp) + fib(n-2, dp);

        return dp[n];
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        long dp[] = new long[n+1];

        for(int i=0; i<=n; i++) {
            dp[i] = -1;
        }

        System.out.println("Fibonacci = " + fib(n, dp));

        sc.close();
    }
}




	
