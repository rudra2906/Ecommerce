package com.ecommerce.exception;

/**
 * Thrown when an application attempts to use Product in a
 * case where an Product was not there.
 */
public class ProductNotFoundException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String errorCode;
	
	public ProductNotFoundException(String message, String errorCode) 
	{
		super(message);
		this.errorCode = errorCode;
	}
	
	public String getErrorCode() {
		return this.errorCode;
	}
}
