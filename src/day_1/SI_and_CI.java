

package day_1;

import java.util.*;
public class SI_and_CI {
	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
	        double p = sc.nextDouble();
	        double n = sc.nextDouble();
	        double r = sc.nextDouble();

	        double SI = (p * n * r)/ 100 ;
	        double CI = p * Math.pow((1 + r/ 100),n)-p;
	        System.out.printf("Simple Interest: %.2f\n", SI);
	        System.out.printf("Compound Interest: %.2f\n", CI);

	        sc.close();
	}
}
