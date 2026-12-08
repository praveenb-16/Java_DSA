package day_2;
import java.util.*;
public class methods {
	//Without parameter
	public static int squareArea() {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		return a*a;
	
	}
	//With parameter
	public static int Area_with_para(int b) {
		return b*b;
	}
	//Method overloading
	public static int Area_with_para(int a, int b) {
		return a*b;
	}
	
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		
	    System.out.println(squareArea());
	    System.out.println(Area_with_para(b));
	    System.out.println(Area_with_para(a,b));
	    
	}
	
}
