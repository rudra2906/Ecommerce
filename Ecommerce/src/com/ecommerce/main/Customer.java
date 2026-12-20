package com.ecommerce.main;

/**
 * Customer Service contains the options which will be selected by the users
 */
import java.util.*;

import com.ecommerce.exception.WrongInputException;
import com.ecommerce.service.CustomerService;

public class Customer {

	public void customerService(Scanner sc) {
		boolean running = true;
		CustomerService service = new CustomerService();
		while (running) {
			System.out.println("**** Customer Menu ****");
			System.out.println("1. Register a customer.");
			System.out.println("2. View customer details.");
			System.out.println("3. Search customer by ID.");
			System.out.println("4. Update customer address.");
			System.out.println("5. View all customers.");
			System.out.println("0. Exit");
			System.out.println("***********************");
			System.out.print("Enter your choice: ");
			try {

				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					service.registerCustomer(sc);
					break;
				case 2:
					service.viewCustomerDetails(sc);
					break;
				case 3:
					service.searchCustomerid(sc);
					break;
				case 4:
					service.updateCustomerAddress(sc);
					break;
				case 5:
					service.viewAllCustomer();
					break;
				case 0:
					System.out.println("Going back to main menu...");
					running = false;
					break;
				default:
					System.out.println("Invalid choice. Please enter correct option.");
				}

			} catch (WrongInputException e) {
				System.out.println("Please enter a valid number.");
			} catch (RuntimeException e) {
				System.out.println(e.getMessage());
			}
		}

	}
}
