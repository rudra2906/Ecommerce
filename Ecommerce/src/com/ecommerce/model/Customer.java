package com.ecommerce.model;

import com.ecommerce.exception.NullValueException;

/**
 * this is CustomerModel
 * 
 */
public class Customer {

	private String customerId;
	private String name;
	private String email;
	private String mobile;
	private String address;

	public Customer(String customerId, String name, String email, String mobile, String address) {
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.address = address;
	}

	public String getCustomerId() {
		return customerId;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getMobile() {
		return mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setName(String name) {
		this.name = validate(name, "Name");
	}

	public void setEmail(String email) {
		this.email = validate(email, "Email");
	}

	public void setMobile(String mobile) {
		this.mobile = validate(mobile, "Mobile");
	}

	public void setAddress(String address) {
		this.address = validate(address, "Address");
	}

	private String validate(String value, String fieldName) {
		if (value == null) {
			throw new NullValueException(fieldName + " Cannot be null", fieldName, "NVEC");
		}
		return value;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("\nCustomer Id: ").append(this.customerId);
		sb.append("\nName: ").append(this.name);
		sb.append("\nEmail: ").append(this.email);
		sb.append("\nMobile: ").append(this.mobile);
		sb.append("\nAddress: ").append(this.address);
		return sb.toString();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || !(o instanceof Customer)) {
			return false;
		}
		Customer customer = (Customer) o;
		return this.customerId.equalsIgnoreCase(customer.customerId);
	}

	@Override
	public int hashCode() {
		return this.customerId.toLowerCase().hashCode();
	}
}
