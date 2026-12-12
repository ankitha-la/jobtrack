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
		while (true) {
			System.out.println("1. Add application");
			System.out.println("2. View applications");
			System.out.println("3. Exit");
			System.out.println("Enter your choice:");
			String choice = sc.nextLine();

			switch (choice) {
			case "1" -> {
				System.out.println("Enter company name:");
				String company = sc.nextLine();
				System.out.println("Enter job role:");
				String role = sc.nextLine();
				applications.add(company + " - " + role);
				System.out.println("Added!");
			}

			case "2" -> {
				if (applications.isEmpty()) {
					// print your message
					System.out.println("No applications yet. Choose 1 to add one.");
				} else {
					// move your for loop here
					for (String a : applications) {
						System.out.println(a);
					}
				}


			}
			case "3" -> {
				return;
			}
			default -> System.out.println("Please enter 1, 2 or 3");
			}
		}
	}
}

