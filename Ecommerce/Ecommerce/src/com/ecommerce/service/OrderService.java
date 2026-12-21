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
//	public Order placeOrder(String customerId) {
//		List<CartItem> cartItems = CartRepository.getCart(customerId);
//
//		if (cartItems.size() == 0) {
//			throw new InvalidOrderException("Cannot place order. cart is empty", "IOE1");
//		}
//
//		// verify stock
//		inventoryService.reduceStockForOrder(cartItems);
//
//
//	}

	// order details
	public void viewOrderDetails(String orderId) {
		Order order = OrderRepository.findByOrderId(orderId);
		System.out.println(order);
	}

	// all order for customer
	// cancel order
	// view all

}
