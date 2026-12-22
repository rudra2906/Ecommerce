package com.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;

import com.ecommerce.exception.InvalidOrderException;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Order;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderRepository;

public class OrderService {

	private static int orderCounter = 1001;
	private InventoryService inventoryService = new InventoryService();

	// generate unique id
	private String generateOrderId() {
		return "ORD-" + (orderCounter++);
	}

	// place an order
	public Order placeOrder(String customerId) {

		List<CartItem> cartItems = CartRepository.getCart(customerId);

		if (cartItems.size() == 0) {
			throw new InvalidOrderException("Cannot place order. Cart is empty", "IOE1");
		}
		// verify stock
		inventoryService.reduceStockForOrder(cartItems);
		// calculating amount
		double totalAmount = 0;
		for (CartItem item : cartItems) {
			totalAmount = totalAmount + item.getTotalPrice();
		}
		// order generate id
		String orderId = generateOrderId();

		Order order = new Order(orderId, customerId, cartItems, totalAmount, Order.STATUS_PLACED, LocalDateTime.now());
		System.out.println("Order placed successfully. Your order id is: " + orderId);

		return order;
	}

	// order details
	public void viewOrderDetails(String orderId) {
		Order order = OrderRepository.findByOrderId(orderId);
		System.out.println(order);
	}

	// all order for customer
	public void viewCustomerOrders(String customerId) {
		List<Order> customerOrders = OrderRepository.findByUserId(customerId);
	}
	// cancel order
	// view all

	public void viewAllOrders() {
		List<Order> allOrders = OrderRepository.getAllOrders();
		if (allOrders.size() == 0) {
			System.out.println("No orders placed.");
		}
		System.out.println("");
	}
}
