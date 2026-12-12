package com;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		//System.out.println("I applied to Infosys");
		//String company = "mavrick";
		//System.out.println("I applied to " + company);
		Scanner sc = new Scanner(System.in);
		ArrayList<String> applications = new ArrayList<>();
		while(true) {
			
		
		System.out.println("Enter company name:");
		String company = sc.nextLine();

		System.out.println("Enter job role:");
		String role = sc.nextLine();
		//String role="Java Developer";
		System.out.println("I applied to "  + company +" for " +role);
		
		applications.add(company + " - " + role);
		
		System.out.println("Add another? (yes/no)");
		String answer = sc.nextLine();
		if (answer.equals("no")) {
			break;
		}
		}
		System.out.println("My applications:");
		for (String a : applications) {
		    System.out.println(a);
		}
		
	}
}