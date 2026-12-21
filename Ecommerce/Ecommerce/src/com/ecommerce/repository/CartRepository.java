package com.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ecommerce.model.CartItem;

public class CartRepository {

	private static Map<String, List<CartItem>> carts = new HashMap<String, List<CartItem>>();

	// matching getCart
	public static List<CartItem> getCart(String customerId) {
		String key = customerId.toLowerCase();
		// avilable not
		if (!carts.containsKey(key)) {
			carts.put(key, new ArrayList<CartItem>());
		}
		return carts.get(key);
	}

	// add a new item to customer cart
	public static void addItem(String customerId, CartItem item) {
		List<CartItem> cartValue = getCart(customerId);
		cartValue.add(item);
	}

	// findItem
	public static CartItem findItem(String customerId, String productId) {
		List<CartItem> cart = getCart(customerId);
		for (CartItem item : cart) {
			if (item.getProductId().equals(productId)) {
				return item;
			}

		}
		return null;

	}

	// remove
	public static boolean removeItem(String customerId, String productId) {
		List<CartItem> cart = getCart(customerId);
		for (int i = 0; i < cart.size(); i++) {
			if (cart.get(i).getProductId().equalsIgnoreCase(productId)) {
				cart.remove(i);
				return true;
			}
		}
		return false;
	}

	// clear item
	public static void clearCart(String customerId) {
		List<CartItem> cart = getCart(customerId);
		cart.clear();
	}
}
