package day_1;

import java.util.*;
public class extract_digits {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the three digit number");
		
		int num = sc.nextInt();
		int h = num/100;
		int t = (num/10) % 10;
		int u = num%10;
		
		System.out.println("Hunderds: " + h + ", Tens : " + t + ", unit digit: " + u);
		sc.close();
	}
}
