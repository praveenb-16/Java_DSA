
package day_1;

import java.util.*;
public class Fahrenheit_to_Celsius_viceversa {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter temperature in Fahrenheit: ");
        double f = scanner.nextDouble();
        double cResult = (f - 32) * 5.0 / 9.0;
        System.out.printf("%.2f°F = %.2f°C%n", f, cResult);

            
        System.out.print("Enter temperature in Celsius: ");
        double c = scanner.nextDouble();
        double fResult = (c * 9.0 / 5.0) + 32;
                System.out.printf("%.2f°C = %.2f°F%n", c, fResult);
                
        

        scanner.close();
    }
}