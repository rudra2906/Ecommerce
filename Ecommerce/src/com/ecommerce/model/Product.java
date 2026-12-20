package com.ecommerce.model;

import com.ecommerce.exception.NegativeValueException;
import com.ecommerce.exception.NullValueException;

/**
 * this is Product model representing an item in the e-commerce store
 * 
 */
public class Product {

	private String productId;
	private String productName;
	private String category;
	private double price;
	private int quantity;
	private String brand;

	public Product(String productId, String productName, String category, double price, int quantity, String brand) {
		this.productId = validate(productId, "Product ID");
		this.productName = validate(productName, "Product Name");
		this.category = validate(category, "Category");
		setPrice(price);
		setQuantity(quantity);
		this.brand = validate(brand, "Brand");
	}

	private String validate(String value, String fieldName) {
		if (value != null) {
			return value;
		} else {
			throw new NullValueException("Cannot be null value", fieldName, "NVE1"); // Exception throw
		}
	}

	public String getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public String getCategory() {
		return category;
	}

	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	public String getBrand() {
		return brand;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public void setPrice(double price) {
		if (price <= 0) {
			throw new NegativeValueException("Price must be greater than 0.", "NVEP1");
		}
		this.price = price;
	}

	public void setQuantity(int quantity) {
		if (quantity < 0) {
			throw new NegativeValueException("Quantity cannot be negative.", "NVEP2");
		}
		this.quantity = quantity;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("\nProduct Id: ").append(this.productId);
		sb.append("\nProduct Name: ").append(this.productName);
		sb.append("\nProduct Category: ").append(this.category);
		sb.append("\nProduct Price: ").append(this.price);
		sb.append("\nProduct Quantity: ").append(this.quantity);
		sb.append("\nProduct Brand: ").append(this.brand);

		return sb.toString();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || !(o instanceof Product)) {
			return false;
		}
		Product product = (Product) o;
		return this.productId.equalsIgnoreCase(product.productId);
	}

	@Override
	public int hashCode() {
		return this.productId.toLowerCase().hashCode();
	}
}
