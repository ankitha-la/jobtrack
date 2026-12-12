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
			System.out.println("3. Delete application");
			System.out.println("4. Exit");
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
					for (int i = 0; i < applications.size(); i++) {
						System.out.println((i + 1) + ". " + applications.get(i));
					}
				}


			}
			case "3" -> {
				System.out.println("Enter the number to delete:");
				try {
					int number = Integer.parseInt(sc.nextLine());
					if (number >= 1 && number <= applications.size()) {
						applications.remove(number - 1);
						System.out.println("Deleted!");
					} else {
						System.out.println("No application with that number.");
					}
				} catch (NumberFormatException e) {
					System.out.println("Please type a number.");
				}
			}
			case "4" -> {
				return;
			}
			default -> System.out.println("Please enter 1, 2, 3 or 4");
			}
		}
	}
}

