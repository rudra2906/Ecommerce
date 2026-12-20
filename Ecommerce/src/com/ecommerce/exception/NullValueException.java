package com.ecommerce.exception;

public class NullValueException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	private String errorCode;
	private String fieldName;

	public NullValueException(String message, String errorCode) {
		super(message);
		this.errorCode = errorCode;
	}

	public NullValueException(String message, String fieldName, String errorCode) {
		super(message);
		this.errorCode = errorCode;
		this.fieldName = fieldName;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public String getFieldName() {
		return this.fieldName;
	}

}
