package day_2;

// Parent Class
class Shape {
	void area() {
		System.out.println("Calculating area of a generic shape...");
	}
}

// Child Class 1
class Circle extends Shape {
	double radius;

	Circle(double radius) {
		this.radius = radius;
	}

	@Override
	void area() {
		double result = Math.PI * radius * radius;
		System.out.printf("Area of Circle: %.2f%n", result);
	}
}

// Child Class 2
class Rectangle extends Shape {
	double length;
	double width;

	Rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}

	@Override
	void area() {
		double result = length * width;
		System.out.println("Area of Rectangle: " + result);
	}
}

public class runtime_polymorphism {
	public static void main(String[] args) {
		
		Shape s;

		s = new Circle(5.0);
		s.area(); 

		s = new Rectangle(4.0, 6.0);
		s.area();
	}
}
