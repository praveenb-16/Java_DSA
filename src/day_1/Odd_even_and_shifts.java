package day_1;

public class Odd_even_and_shifts {
	public static void main(String[] args) {
		int n = 5;
		
		String status = ((n & 1) == 0)? "Even" : "Odd";
		
		int multiplied = n << 1;
		
		System.out.println(n + " is " + status);
		System.out.println(n + " multiplied by 2 using left shift: " + multiplied);
	}
}
