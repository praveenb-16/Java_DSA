package day_2;

import java.util.*;
public class maximum_num_using_method {
	public static int maximum(int a, int b, int c) {
		if (a>b && a>c) {
			return a;
		}
		else if(b>a && b>c) {
			return b;
		}
		else {
			return c;
		}
		
	}
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter three numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		System.out.println(maximum(a,b,c));
		sc.close();
	}
}
