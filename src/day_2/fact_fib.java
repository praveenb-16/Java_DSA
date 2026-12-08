package day_2;
import java.util.*;
public class fact_fib {
	public static int fact(int n) {
		if(n <= 1) {
			return 1;
		}
		return n*fact(n-1);
	}
	public static int fib(int n) {
		if(n <= 1) {
			return n;
		}
		return fib(n-1)+ fib(n-2);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println("Factorial of " + n + " is: " + fact(n));
		System.out.println("Fib of "+  n + " is: " + fib(n));
		
		sc.close();
	}
}
