package com.ecommerce.exception;

public class NegativeValueException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String errorCode;

	public NegativeValueException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}
}
