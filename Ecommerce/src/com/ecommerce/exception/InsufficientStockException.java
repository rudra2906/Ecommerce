package com.ecommerce.exception;

/**
 * Thrown when an Product stock was not there and customer attempt to use the
 * product
 */
public class InsufficientStockException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String errorCode;

	public InsufficientStockException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}
}