package application;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

import entities.*;

public class Program {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of employees: ");
		int n = sc.nextInt();
		
		ArrayList<Employee> employees = new ArrayList<>();
		
		for(int i = 0; i<n; i++) {
			System.out.println("Employee #" + (i+1) + " data:");
			
			System.out.print("Outsourced (y/n)? ");
			char outsourced = sc.next().charAt(0);
			sc.nextLine();
			
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Hours: ");
			int hours = sc.nextInt(); 
			System.out.print("Value per hour: ");
			double valuePerHour = sc.nextDouble();
			
			if(outsourced == 'y') {
				System.out.print("Additional charge: ");
				double additionalCharge = sc.nextDouble();
				
				employees.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
			} else {
				employees.add(new Employee(name, hours, valuePerHour));
			}
		}
		
		System.out.println();
		System.out.println("PAYMENTS:");

		for(int i = 0; i<employees.size(); i++) {
			System.out.println(employees.get(i).toString());
		}
		sc.close();
	}
}
