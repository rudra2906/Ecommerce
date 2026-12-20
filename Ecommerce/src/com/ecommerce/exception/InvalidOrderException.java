package com.ecommerce.exception;

/**
 * Thrown when someone give the invalid order.
 */
public class InvalidOrderException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String errorCode;

	public InvalidOrderException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}
}