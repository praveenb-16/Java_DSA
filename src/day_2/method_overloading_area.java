package day_2;
import java.util.*;
public class method_overloading_area {
	public static double area(int r) {
		double circle_area = 3.14 * r * r;
		return circle_area;
	}
	public static int area(int l, int b) {
		int rectangle_area = l * b;
		return rectangle_area;
	}
	public static double area(double base, double height) {
		double triangle_area = 0.5 * base * height;
		return triangle_area;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int r = sc.nextInt();
		System.out.println("The area of the Circle: " + area(r));
		int l = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("The area of the rectangle: " + area(l, b));
		double base = sc.nextInt();
		double height = sc.nextInt();
		System.out.println("The area of the triangle: " + area(base, height));
		sc.close();
	}
	
	

}
