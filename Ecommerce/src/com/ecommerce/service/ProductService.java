package com.ecommerce.service;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;

public class ProductService {

	public void addProduct(Scanner sc) {

		try {
			System.out.println("Enter product Id: ");
			String productId = sc.nextLine();
			System.out.println("Enter product Name: ");
			String productName = sc.nextLine();

			System.out.println("Enter category of product: ");
			String category = sc.nextLine();

			System.out.println("Enter price of the product:");
			double price = sc.nextDouble();
			sc.nextLine();

			System.out.println("Enter quantity of product: ");
			int quantity = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter brand of product: ");
			String brand = sc.nextLine();

			Product product = new Product(productId, productName, category, price, quantity, brand);

			ProductRepository.addProduct(product);

		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
		}

		catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	// View all products.
	public void viewProduct() {
		try {
			ProductRepository.viewAllProduct();
		} catch (ProductNotFoundException e) {
			System.out.println("[Error] " + e.getMessage());
		} catch (Exception e) {
			System.out.println("[Error] " + e.getMessage());
		}
	}

	// Search product by ID
	public void searchProductById(Scanner sc) {

		System.out.print("Enter product ID: ");
		String id = sc.nextLine();
		Product p = ProductRepository.findById(id);
		System.out.println(p);

	}

	// Search products by name
	public void searchProductByName(Scanner sc) {

		System.out.println("Enter product name: ");
		String name = sc.nextLine();
		ArrayList<Product> list = ProductRepository.findByName(name);
		for (Product p : list) {
			System.out.println(p);
		}

	}

	// Search products by category
	public void searchProductsByCategory(Scanner sc) {

		System.out.print("Enter product category: ");
		String category = sc.nextLine();
		ArrayList<Product> list = ProductRepository.findByCategory(category);
		for (Product p : list) {
			System.out.println(p);
		}

	}

	// Update product price
	public void updateProductPrice(Scanner sc) {

		System.out.println("ENter product Id: ");
		String id = sc.nextLine();
		System.out.println("Enter new Price: ");
		double price = sc.nextDouble();
		sc.nextLine();
		ProductRepository.updatePrice(id, price);

	}

	// Update product price.
	public void updateProductQuantity(Scanner sc) {

		System.out.println("ENter product Id: ");
		String id = sc.nextLine();
		System.out.println("Enter quantity: ");
		int quantity = sc.nextInt();
		sc.nextLine();

		ProductRepository.updateQuantity(id, quantity);

	}

	// Update product quantity
	public void deleteProduct(Scanner sc) {

		System.out.print("Enter product ID to delete: ");
		String id = sc.nextLine();
		ProductRepository.deleteProduct(id);
	}

	// searching by brand
	public void searchProductsByBrand(Scanner sc) {
		System.out.println("Enter brand name: ");
		String brand = sc.nextLine();
		if (brand.length() == 0) {
			System.out.println("Brand name cannot be empty");
		}
		ArrayList<Product> l = ProductRepository.findByBrand(brand);
		for (Product p : l) {
			System.out.println(p);
		}
	}

	// searching by price between range

	public void searchProductsByPriceRange(Scanner sc) {
		try {
			System.out.println("Enter minimum price: ");
			double minPrice = sc.nextDouble();
			sc.nextLine();
			System.out.println("Enter maximum price: ");
			double maxPrice = sc.nextDouble();
			sc.nextLine();

			ArrayList<Product> listPrice = ProductRepository.findByPriceRange(minPrice, maxPrice);
			for (Product p : listPrice) {
				System.out.println(p);
			}
		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.out.println("Invalid price. please enter number only.");
		} catch (Exception e) {
			System.out.println("[Error] ");
		}

	}

}
