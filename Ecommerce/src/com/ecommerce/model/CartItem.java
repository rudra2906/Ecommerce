package com.ecommerce.model;

import com.ecommerce.exception.InvalidQuantityException;

/**
 * this is Cart model
 * 
 */
public class CartItem {

	private String productId;
	private String productName;
	private double price;
	private int quantity;
	private double totalPrice;

	public CartItem(String productId, String productName, double price, int quantity, double totalPrice) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;

	}

	public String getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public void setQuantity(int quantity) {
		if (quantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than 0", "IQE1");
		}
		this.quantity = quantity;
		this.totalPrice = this.price * this.quantity;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("\nProduct ID:").append(this.productId);
		sb.append("\nName: ").append(this.productName);
		sb.append("\nPrice: ").append(this.price);
		sb.append("\nQuantity: ").append(this.quantity);
		sb.append("\nTotal: ").append(this.totalPrice);
		return sb.toString();
	}
}
