package com.ecommerce.exception;

/**
 * thrown When customer is already there.
 */
public class ExistingCustomerException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private String errorCode;

	public ExistingCustomerException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

}