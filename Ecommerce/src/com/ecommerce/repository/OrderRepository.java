package com.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.exception.InvalidOrderException;
import com.ecommerce.model.Order;

public class OrderRepository {

	private static List<Order> orders = new ArrayList<Order>();

	// add new order
	public static void addOrder(Order order) {
		orders.add(order);
	}

	// find by id
	public static Order findByOrderId(String orderId) {
		for (Order o : orders) {
			if (o.getOrderId().equals(orderId)) {
				return o;
			}
		}
		throw new InvalidOrderException("Order with this id not available", "IOE1");
	}

	// find by user id

	public static List<Order> findByUserId(String userId) {
		List<Order> order = new ArrayList<Order>();
		for (Order o : orders) {
			if (o.getCustomerId().equals(userId)) {
				order.add(o);
			}
		}
		
		throw new InvalidOrderException("Order with this user id is not available", "IOE2");
	}

	// all order
	public static List<Order> getAllOrders() {
		return orders;
	}
}
