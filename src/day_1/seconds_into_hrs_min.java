
package day_1;

import java.util.*;
public class seconds_into_hrs_min {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value in seconds: ");
		int sec = sc.nextInt();
		
		double sec_to_hr = sec / 3600;
		double sec_to_min = sec / 60;
		
		System.out.println("The Hours is:" + sec_to_hr );
		System.out.println("The minutes is:" + sec_to_min);
		System.out.println("The seconds is:" + sec);
		sc.close();
	}
	
	

}
