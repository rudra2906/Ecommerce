package com.ecommerce.exception;

public class WrongInputException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String errorCode;
	
	public WrongInputException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return this.errorCode;
	}
}
