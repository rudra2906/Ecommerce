package com.ecommerce.exception;
/**
 * Thrown when an application attempts to use Customer in a case where an
 * Customer was not there.
 */
public class CustomerNotFoundException extends RuntimeException {


	private static final long serialVersionUID = 1L;

	private String errorCode;

	public CustomerNotFoundException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}
}