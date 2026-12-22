package com.ecommerce.main;

import java.util.*;

import com.ecommerce.exception.WrongInputException;

/**
 * Ecommerce Application where buyer can buy the product and seller can sell
 * their product It has a Admin, Customer
 * 
 * 
 */
public class Driver {

	static {
		System.out.println("******** Ecommerce Application********");
	}

	public static void main(String args[]) {

		try (Scanner sc = new Scanner(System.in)) {

			boolean running = true;
			while (running) {
				System.out.println("\n***** Main Menu *****");
				System.out.println("1. Admin");
				System.out.println("2. Customer");
				System.out.println("3. Exit");
				System.out.println("***************");
				System.out.print("Please Enter your choice: ");

				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					System.out.println("Admin section selected.");
					Admin admin = new Admin();
					admin.adminService(sc);
					break;

				case 2:
					System.out.println("Customer section selected.");
					Customer customer = new Customer();
					customer.customerService(sc);
					break;

				case 3:
					System.out.println("Exiting from program...");
					running = false;
					break;

				default:
					System.out.println("Invalid choice. Please enter 1, 2, or 3.");
				}

			}
		} catch (WrongInputException e) {
			System.out.println("Please enter a valid number.");

		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}

	}

}
