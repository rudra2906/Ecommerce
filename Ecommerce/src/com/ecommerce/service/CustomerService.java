package com.ecommerce.service;

import java.util.Scanner;

import com.ecommerce.exception.NullValueException;
import com.ecommerce.exception.WrongInputException;
import com.ecommerce.model.Customer;
import com.ecommerce.repository.CustomerRepository;

public class CustomerService {

	public void registerCustomer(Scanner sc) {
		try {
			System.out.println("Enter the customer Id: ");
			String customerId = validateCustomerId(sc.nextLine());

			System.out.println("Enter your name: ");
			String name = validateName(sc.nextLine());

			System.out.println("Enter your email id: ");
			String email = validateEmail(sc.nextLine());

			System.out.println("Enter your mobile Number");
			String mobile = validateMobileNumber(sc.nextLine());

			System.out.println("Enter your address: ");
			String address = validateAddress(sc.nextLine());

			Customer customer = new Customer(customerId, name, email, mobile, address);
			CustomerRepository.addCustomer(customer);

		} catch (NullValueException e) {
			System.out.println("Message: " + e.getMessage() + " Error Code: " + e.getErrorCode());
		} catch (WrongInputException e) {
			System.out.println("Message: " + e.getMessage() + " Error Code: " + e.getErrorCode());
		} catch (Exception e) {
			System.out.println("[Error]  Something went wrong. " + e.getMessage());
		}
	}

	/**
	 * validation for customer input
	 * 
	 */
	private String validate(String value, String fieldName) {
		if (value == null) {
			throw new NullValueException(fieldName + " Cannot be null", fieldName, "NVEC");
		}
		return value;
	}

	private String validateCustomerId(String value) {

		return validate(value, "Customer Id");
	}

	private String validateName(String value) {

		validate(value, "Name");
		if (value.length() < 3) {
			throw new WrongInputException("Name should be at least 3 letters.", "WIE1");
		}
		return value;
	}

	private String validateEmail(String value) {

		validate(value, "Email Id");
		if (!(value.contains("@")) || !(value.contains(".")) || (value.contains(" "))) {
			throw new WrongInputException("Email id is wrong.", "WIECS1");
		}
		return value;

	}

	private String validateMobileNumber(String value) {
		validate(value, "mobile Number");
		if (value.length() != 10) {
			throw new WrongInputException("Mobile number is wrong", "WIECS2");
		}
		for (int i = 0; i < value.length(); i++) {
			if (!Character.isDigit(value.charAt(i))) {
				throw new WrongInputException("Mobile number must contains only digits", "WIECS2");

			}
		}
		return value;
	}

	private String validateAddress(String value) {
		validate(value, "Address");

		if (value.length() < 10) {
			throw new WrongInputException("Invalid Address.", "WIECS3");
		}
		return value;
	}

	//view customer details
	public void viewCustomerDetails(Scanner sc) {
		System.out.println("Enter customer id: ");
		String id = sc.nextLine();
		Customer c = CustomerRepository.findById(id);
		System.out.println(c);
	}

	public void searchCustomerid(Scanner sc) {
		System.out.println("Enter customer id to search: ");
		String id = sc.nextLine();
		Customer c = CustomerRepository.findById(id);
		System.out.println(c);
	}

	public void updateCustomerAddress(Scanner sc) {
		System.out.println("Enter customer id: ");
		String id = sc.nextLine();
		System.out.println("Enter new address: ");
		String newAddress = sc.nextLine();
		CustomerRepository.updateAddress(id, newAddress);
	}
	public void viewAllCustomer() 
	{
		CustomerRepository.viewAllCustomers();
	}
}
