package day_1;

import java.util.*;
public class AreaPerimeter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int l = sc.nextInt();
		int b = sc.nextInt();
		
		int area_r = l*b;
		int perimeter_r = 2 *(l +b);
		
		System.out.println("Area of Rectangle:" + area_r);
		System.out.println("Perimeter of Rectangle: " + perimeter_r);
		
		int a = sc.nextInt();
		
		int area_s = a*a;
		int perimeter_s = 4 * a;
		
		System.out.println("Area of Square:" + area_s);
		System.out.println("Perimeter of Square: " + perimeter_s);
		
		double area_t = 0.5 *(l *b);
		
		System.out.println("Area of triangle:" + area_t);
		
		
		
		
		
		
	}
}
