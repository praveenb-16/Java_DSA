package day_2;


abstract class Vehicle {
	String brand;

	Vehicle(String brand) {
		this.brand = brand;
	}
	void displayBrand() {
		System.out.println("Brand: " + brand);
	}

	abstract void start();
}

class Car extends Vehicle {
	Car(String brand) {
		super(brand);
	}

	@Override
	void start() {
		System.out.println(brand + " Car starts with a push button.");
	}
}

class Bike extends Vehicle {
	Bike(String brand) {
		super(brand);
	}

	@Override
	void start() {
		System.out.println(brand + " Bike starts with a self-start switch.");
	}
}

public class AbstractVehicle {
	public static void main(String[] args) {
		Vehicle v1 = new Car("Hyundai");
		v1.displayBrand();
		v1.start();

		Vehicle v2 = new Bike("Royal Enfield");
		v2.displayBrand();
		v2.start();
	}
}
