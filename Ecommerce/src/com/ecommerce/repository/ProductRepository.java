package com.ecommerce.repository;

import com.ecommerce.exception.ExistingProductException;
import com.ecommerce.exception.NegativeValueException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.Product;
import java.util.*;

public class ProductRepository {

	private static List<Product> products = new ArrayList<Product>();

	// add a new product
	public static void addProduct(Product p) {
		// if product already contains
		if (products.contains(p)) {
			throw new ExistingProductException("Product already present", "PAP1");
		}
		products.add(p);
		System.out.println("Product Added.");
	}

	// view all product
	public static void viewAllProduct() {
		if (products.size() == 0) {
			throw new ProductNotFoundException("No Product is present", "PNFE2");
		}
		for (Product p : products) {
			System.out.println(p);
		}

	}

	// search by id
	public static Product findById(String id) {
		for (Product p : products) {
			if (p.getProductId().equalsIgnoreCase(id)) { // if i have 2 lakh product -- sir  --> it can be done
				return p;
			}
		}
		throw new ProductNotFoundException("Product with ID " + id + " not found", "PNFE3");
	}

	// seearch by name
	public static ArrayList<Product> findByName(String name) {
		ArrayList<Product> answer = new ArrayList<Product>();
		for (Product p : products) {
			if (p.getProductName().toLowerCase().contains(name.toLowerCase())) {
				answer.add(p);
			}
		}
		if (answer.size() == 0) {
			throw new ProductNotFoundException("No product found with name ", "PNFE4");

		}
		return answer;
	}

	// search by categeory
	public static ArrayList<Product> findByCategory(String category) {
		ArrayList<Product> answerCategory = new ArrayList<Product>();
		for (Product p : products) {
			if (p.getCategory().equalsIgnoreCase(category)) {
				answerCategory.add(p);
			}
		}
		if (answerCategory.size() == 0) {
			throw new ProductNotFoundException("No product found with category ", "PNFE5");

		}
		return answerCategory;
	}

	// update price admin
	public static void updatePrice(String id, double newPrice) {
		if (newPrice <= 0) {
			throw new NegativeValueException("Price must be greater than 0", "NVE1");
		}
		Product p = findById(id);
		p.setPrice(newPrice);
		System.out.println("Product price updated.");
	}

	// update pdt quantity
	public static void updateQuantity(String id, int newQuantity) {
		if (newQuantity < 0) {
			throw new NegativeValueException("Quantity cannot be negative", "NVE1");
		}
		Product p = findById(id);
		p.setQuantity(newQuantity);
		System.out.println("Product quantity updated.");
	}

	// delete product
	public static void deleteProduct(String id) {
		Product p = findById(id);
		products.remove(p);
		System.out.println("Product deleted.");
	}

	// ----------------------------------------------------------------------
	// search by brand
	public static ArrayList<Product> findByBrand(String brand) {
		ArrayList<Product> result = new ArrayList<Product>();
		for (Product p : products) {
			if (p.getBrand().equalsIgnoreCase(brand)) {
				result.add(p);
			}
		}
		if (result.size() == 0) {
			throw new ProductNotFoundException("No product found for brand: " + brand, "PNFE6");
		}
		return result;
	}

	// search by price range
	public static ArrayList<Product> findByPriceRange(double minPrice, double maxPrice) {
		if (minPrice < 0 || maxPrice < 0) {
			System.out.println("Price cannot be negative.");
		}
		if (minPrice > maxPrice) {
			System.out.println("Minimum price cannot be greater than maximum price");
		}
		ArrayList<Product> result = new ArrayList<Product>();
		for (Product p : products) {
			if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice) {
				result.add(p);
			}
		}
		if (result.size() == 0) {
			throw new ProductNotFoundException("No product found between: " + minPrice + " and " + maxPrice, "PNFE7");
		}
		return result;
	}
}
