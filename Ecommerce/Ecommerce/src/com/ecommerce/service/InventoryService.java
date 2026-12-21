package com.ecommerce.service;

import java.util.List;

import com.ecommerce.exception.InsufficientStockException;
import com.ecommerce.exception.InvalidQuantityException;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;

public class InventoryService {

	// stock available
	public void checkStock(String productId, int requireQuantity) {
		if (requireQuantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than zero", "IQE1");
		}
		Product product = ProductRepository.findById(productId);
		if (requireQuantity > product.getQuantity()) {

			throw new InsufficientStockException("Not available this much units", "ISE2");
		}
	}

	// checkstock for item for every product in list
	public void checkStockForCart(List<CartItem> items) {
		for (CartItem item : items) {
			checkStock(item.getProductId(), item.getQuantity());
		}
	}

	// reduce stock
	public void reduceStockForOrder(List<CartItem> items) {
		checkStockForCart(items);
		for (CartItem item : items) {
			Product product = ProductRepository.findById(item.getProductId());
			product.setQuantity(product.getQuantity() - item.getQuantity());
		}
	}

}
