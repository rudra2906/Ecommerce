package com.ecommerce.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
/**
 * this is Order model
 * 
 */
import java.util.List;

public class Order {

	public static final String STATUS_PLACED = "PLACED";
	public static final String STATUS_CONFIRMED = "CONFIRMED";
	public static final String STATUS_SHIPPED = "SHIPPED";
	public static final String STATUS_DELIVERED = "DELIVERED";
	public static final String STATUS_CANCELLED = "CANCELLED";

	private String orderId;
	private String customerId;
	private List<CartItem> items;
	private double totalAmount;
	private String orderStatus;
	private LocalDateTime orderDate;

	public Order(String orderId, String customerId, List<CartItem> items, double totalAmount, String orderStatus,
			LocalDateTime orderDate) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.items = new ArrayList<CartItem>(items);
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}

	public String getOrderId() {
		return orderId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public List<CartItem> getItems() {
		return items;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("\nOrder Id: ").append(orderId);
		sb.append("\nCustomer Id: ").append(customerId);
		sb.append("\nDate: ").append(orderDate);
		sb.append("\nStatus: ").append(orderStatus);
		sb.append("\nTotal Amount: ").append(totalAmount);
		sb.append("\nItems: ");
		for (CartItem item : items) {
			sb.append("\n - ").append(item);
		}
		return sb.toString();

	}

}
