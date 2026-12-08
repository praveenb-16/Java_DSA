package day_2;

import java.util.*;
public class Drink_making_machine {
	public static String Coffe_making_machine(String Powder) {
		return "Milk" + Powder + " without any Addon is Ready!!!";
	}
	public static String Coffe_making_machine(String Powder, String Addon) {
		return "Milk" + Powder + " with " + Addon + " is Ready!!!";
	}
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Powder to mix with Milk: ");
		String Powder = sc.nextLine();
		System.out.print("Enter the Addon to mix with Milk " + Powder + ": ");
		String Addon = sc.nextLine();
		System.out.println(Coffe_making_machine(Powder));
		System.out.println(Coffe_making_machine(Powder, Addon));
		
		
	}
	
}
