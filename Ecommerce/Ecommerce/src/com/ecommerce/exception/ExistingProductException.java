package com.ecommerce.exception;

/**
 * thrown When product is already there and admin is storing it again.
 */
public class ExistingProductException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private String errorCode;

	public ExistingProductException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

}
