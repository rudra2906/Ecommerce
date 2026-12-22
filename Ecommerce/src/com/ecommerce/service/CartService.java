package com.ecommerce.service;

import java.util.List;

import com.ecommerce.exception.InvalidQuantityException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Product;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.ProductRepository;

public class CartService {

	private InventoryService inventoryService = new InventoryService();

	// adding to cart
	public void addToCart(String customerId, String productId, int quantity) {

		// validation for quantity
		if (quantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than zero", "IQE1");
		}

		// if existing
		CartItem existingItem = CartRepository.findItem(customerId, productId);

		if (existingItem != null) {
			int newQty = existingItem.getQuantity() + quantity;
			inventoryService.checkStock(productId, newQty);
			existingItem.setQuantity(newQty);
			System.out.println("Product quantity updated.");
			return;
		}

		inventoryService.checkStock(productId, quantity);
		Product product = ProductRepository.findById(productId);
		CartItem newItem = new CartItem(product.getProductId(), product.getProductName(), product.getPrice(), quantity);

		CartRepository.addItem(customerId, newItem);
		System.out.println("Product added to cart.");
	}

	// Remove product from cart
	public void removeFromCart(String customerId, String productId) {
		boolean removed = CartRepository.removeItem(customerId, productId);
		if (!removed) {
			throw new ProductNotFoundException("Product with this id is not available", "PNFECS1");
		}
		System.out.println("Product removed from cart.");
	}

	// increase qntty
	public void increaseQuantity(String customerId, String productId, int amount) {
		if (amount <= 0) {
			throw new InvalidQuantityException("Amount should be greater than zero", "IQE2");
		}
		CartItem item = CartRepository.findItem(customerId, productId);

		if (item == null) {
			throw new ProductNotFoundException("Product is not in your cart", "PNFC2");
		}

		int newQty = item.getQuantity() + amount;
		// inventoryService.checkStock(productId, newQty); //sir's suggestion
		item.setQuantity(newQty);
		System.out.println("Cart quantity increased to: " + newQty);
	}

	// decrease qntty
	public void decreaseQuantity(String customerId, String productId, int amount) {

		if (amount <= 0) {
			throw new InvalidQuantityException("Amount should be greater than zero", "IQE3");
		}
		CartItem item = CartRepository.findItem(customerId, productId);

		if (item == null) {
			throw new ProductNotFoundException("Product is not in your cart with this id: " + productId, "PNFEC3");
		}
		int newQty = item.getQuantity() - amount;
		if (newQty <= 0) {
			CartRepository.removeItem(customerId, productId);
			System.out.println("Product removed form cart.");
		}
		item.setQuantity(newQty);
		System.out.println("Cart quantity decreased to: " + newQty);
	}

	// view cart
	public void viewCart(String customerId) {
		List<CartItem> cart = CartRepository.getCart(customerId);
		if (cart.size() == 0) {
			System.out.println("Your cart is empty.");
			return;
		}
		System.out.println("\n**** Your Cart ****");
		for (CartItem item : cart) {
			System.out.println(item);
		}
		System.out.println("Total Cart Value: " + calculateTotal(customerId));
	}

	// calculating cart
	public double calculateTotal(String customerId) {
		List<CartItem> cart = CartRepository.getCart(customerId);
		double total = 0;
		for (CartItem item : cart) {
			total = total + item.getTotalPrice();
		}
		return total;
	}

	// clean cart
	public void clearCart(String customerId) {
		CartRepository.clearCart(customerId);
		System.out.println("Cart Cleared.");
	}

}
