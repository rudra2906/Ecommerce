package com.ecommerce.model;

/**
 * this is Order model
 * 
 */
import java.util.List;

public class Order {

	private String orderId;
	private String customerId;
	private List<CartItem> l;
	private double totalAmount;
	private String orderStatus;
	private String orderDate;

	public Order(String orderId, String customerId, List<CartItem> l, double totalAmount, String orderStatus,
			String orderDate) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.l = l;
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

	public List<CartItem> getL() {
		return l;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public String getOrderDate() {
		return orderDate;
	}

}
