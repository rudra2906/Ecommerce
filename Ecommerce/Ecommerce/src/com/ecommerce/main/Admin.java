package com.ecommerce.main;

/**
 * Admin Service contains the options which will be selected by the Admin
 */
import java.util.*;

import com.ecommerce.exception.NegativeValueException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.exception.WrongInputException;
import com.ecommerce.service.CustomerService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;

public class Admin {

	private void updateProductMenu(Scanner sc, ProductService p) {
		boolean running = true;
		while (running) {
			System.out.println("\n*** Update Product ***");
			System.out.println("1. Update Price");
			System.out.println("2. Update Quantity");
			System.out.println("0. Exit");
			System.out.println("Enter your choice: ");

			try {
				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					p.updateProductPrice(sc);
					break;
				case 2:
					p.updateProductQuantity(sc);
					break;
				case 0:
					System.out.println("Back to product menu");
					running = false;
					break;
				default:
					System.out.println("Invalid choice. please enter 1 or 2.");
				}
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid Number.");
				sc.nextLine();
			} catch (NegativeValueException e) {
				System.out.println(e.getMessage() + "[Error Code: ]" + e.getErrorCode());
				sc.nextLine();
			} catch (Exception e) {
				System.out.println("[Unexpected Error] - We are working on it...");
				sc.nextLine();
			}
		}
	}

	public void searchProductMenu(Scanner sc, ProductService p) {

		boolean running = true;
		while (running) {

			System.out.println("\n*** Search Product ***");
			System.out.println("1. Search by Name");
			System.out.println("2. Search by Category");
			System.out.println("3. Search by Brand");
			System.out.println("4. Search by Price Range");
			System.out.println("0. Exit");
			System.out.print("Enter your choice: ");

			try {
				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					p.searchProductByName(sc);
					break;
				case 2:
					p.searchProductsByCategory(sc);
					break;
				case 3:
					p.searchProductsByBrand(sc);
					break;
				case 4:
					p.searchProductsByPriceRange(sc);
					break;
				case 0:
					System.out.println("Back to admin menu");
					running = false;
					break;
				default:
					System.out.println("Invalid choice. Please enter form 1 to 4.");
				}

			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number");
				sc.nextLine();
			} catch (ProductNotFoundException e) {
				System.out.println(e.getMessage() + " [Error Code:] " + e.getErrorCode());

			} catch (Exception e) {
				System.out.println("[Unexpected Error]");

			}
		}
	}

	public void adminService(Scanner sc) {

		ProductService p = new ProductService();
		CustomerService customerService = new CustomerService();
		OrderService orderService = new OrderService();
		boolean running = true;

		while (running) {
			System.out.println("\n**** Product Menu ****");
			System.out.println("1. Add Product");
			System.out.println("2. View Products");
			System.out.println("3. Search Product");
			System.out.println("4. Update Product");
			System.out.println("5. Delete Product");
			System.out.println("6. View Customers");
			System.out.println("7. View All Orders");
			System.out.println("0. Exit");
			System.out.println("\n***************");
			System.out.print("Enter your choice: ");

			try {

				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					p.addProduct(sc);
					break;
				case 2:
					p.viewProduct();
					break;
				case 3:
					searchProductMenu(sc, p);
					break;
				case 4:
					updateProductMenu(sc, p);
					break;
				case 5:
					p.deleteProduct(sc);

					break;
				case 6:
					customerService.viewAllCustomer();

					break;
				case 7:
					//orderService.viewAllOrders();
					;

					break;
				case 0:
					System.out.println("Back to main menu");
					running = false;
					break;
				default:
					System.out.println("Invalid choice. Please enter a number from 0 to 5.");
					break;

				}

			} catch (WrongInputException e) {
				System.out.println(e.getMessage());
				sc.nextLine();
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number");
				sc.nextLine();
			} catch (RuntimeException e) {
				System.out.println(e.getMessage());
				sc.nextLine();
			}

		}

	}
}
