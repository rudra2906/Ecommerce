package com.ecommerce.exception;

/**
 * Thrown when someone give the quantity negative or zero.
 */
public class InvalidQuantityException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String errorCode;

	public InvalidQuantityException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}
}