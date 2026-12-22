package com.ecommerce.main;

/**
 * Customer Service contains the options which will be selected by the users
 */
import java.util.InputMismatchException;
import java.util.Scanner;

import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.exception.WrongInputException;
import com.ecommerce.service.CartService;
import com.ecommerce.service.CustomerService;
import com.ecommerce.service.ProductService;

public class Customer {

	public void customerService(Scanner sc) {
		boolean running = true;
		CustomerService service = new CustomerService();
		ProductService productService = new ProductService();
		CartService cartService = new CartService();

		while (running) {
			System.out.println("**** Customer Menu ****");
			System.out.println("1. Register a customer.");
			System.out.println("2. View customer details.");
			System.out.println("3. Search customer by ID.");
			System.out.println("4. Update customer address.");
			System.out.println("5. View all customers.");
			System.out.println("6. View all products");
			System.out.println("7. Search Products");
			System.out.println("8. Cart Options");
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
				case 6:
					productService.viewProduct();
					break;
				case 7:
					searchProductMenu(sc, productService);
					break;
				case 8:
					cartMenu(sc, cartService);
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
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
			} catch (RuntimeException e) {
				System.out.println(e.getMessage());
			}
		}

	}

	private void searchProductMenu(Scanner sc, ProductService productService) {
		boolean running = true;

		while (running) {
			System.out.println("*** search Product ***");
			System.out.println("1. Search by Name");
			System.out.println("2. Search by Category");
			System.out.println("3. Search by Brand");
			System.out.println("4. Search by Price Range");
			System.out.println("0. Exit");
			System.out.println("Enter your choice: ");
		}

		try {
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				productService.searchProductByName(sc);
				break;
			case 2:
				productService.searchProductsByCategory(sc);
				break;
			case 3:
				productService.searchProductsByBrand(sc);
				break;
			case 4:
				productService.searchProductsByPriceRange(sc);
				break;
			case 0:
				System.out.println("Back to customer menu");
				running = false;
				break;
			default:
				System.out.println("Invalid choice, enter from 0 to 4");

			}
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid number.");
		} catch (ProductNotFoundException e) {
			System.out.println("[Error] " + e.getMessage() + " Code: " + e.getErrorCode());
		} catch (RuntimeException e) {
			System.out.println("[Error] " + e.getMessage());
		}

	}

	private void cartMenu(Scanner sc, CartService cartService) {
		boolean running = true;
		while (running) {
			System.out.println(" *** Cart Menu *** ");
			System.out.println("1. Add Product to Cart");
			System.out.println("2. View cart");
			System.out.println("3. Increase Quantity");
			System.out.println("4. Decrease Quantity");
			System.out.println("5. Remove product from cart");
			System.out.println("6. Clear Cart");
			System.out.println("7. Exit");
			System.out.println("Enter your choice: ");
		}
		try {
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1: {
				System.out.println("Enter customer id: ");
				String customerId = sc.nextLine();
				System.out.println("Enter product id: ");
				String productId = sc.nextLine();
				System.out.println("Enter quantity: ");
				int qty = sc.nextInt();
				sc.nextLine();
				cartService.addToCart(customerId, productId, qty);
				break;
			}
			case 2: {
				System.out.println("Enter customer id: ");
				String customerId = sc.nextLine();
				cartService.viewCart(customerId);
				break;
			}
			case 3: {
				System.out.println("Enter customer id: ");
				String customerId = sc.nextLine();
				System.out.println("Enter product id: ");
				String productId = sc.nextLine();
				System.out.println("Enter amount to increase: ");
				int amt = sc.nextInt();
				sc.nextLine();
				cartService.increaseQuantity(customerId, productId, amt);
				break;
			}
			case 4: {
				System.out.println("Enter customer id: ");
				String customerId = sc.nextLine();
				System.out.println("Enter product id: ");
				String productId = sc.nextLine();
				System.out.println("Enter amount to decrease: ");
				int amt = sc.nextInt();
				sc.nextLine();
				cartService.decreaseQuantity(customerId, productId, amt);
				break;
			}
			case 5: {
				System.out.println("Enter customer id: ");
				String customerId = sc.nextLine();
				System.out.println("Enter product id to remove: ");
				String productId = sc.nextLine();

				cartService.removeFromCart(customerId, productId);
				break;
			}
			case 6: {
				System.out.println("Enter customer id: ");
				String customerId = sc.nextLine();

				cartService.clearCart(customerId);
				break;
			}
			case 0:
				System.out.println("Back to customer menu");
				running = false;
				break;
			default:
				System.out.println("Invalid choice, enter from 0 to 4");
				break;
			}
		} catch (InputMismatchException e) {

			System.out.println("Please enter a valid number:");
			sc.nextLine();

		}
	}
}
