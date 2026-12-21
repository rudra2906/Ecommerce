package com.ecommerce.repository;

import java.util.*;

import com.ecommerce.exception.CustomerNotFoundException;
import com.ecommerce.exception.ExistingCustomerException;
import com.ecommerce.exception.NullValueException;
import com.ecommerce.model.Customer;

public class CustomerRepository {

	private static Map<String, Customer> customers = new HashMap<String, Customer>();
	private static Set<String> registeredEmails = new HashSet<String>();

	// register a new Customer
	public static void addCustomer(Customer c) {
		// doing normilization
		String key = c.getCustomerId().toLowerCase();
		String emailKey = c.getEmail().toLowerCase();

		if (customers.containsKey(key)) {
			throw new ExistingCustomerException("Customer with key already present", "ECE1");
		}
		if (registeredEmails.contains(emailKey)) {
			throw new ExistingCustomerException("Customer with that email already present", "ECE2");

		}
		customers.put(key, c);
		registeredEmails.add(emailKey);
		System.out.println("Customer Registered Successfully.");
	}

	// search customer id
	public static Customer findById(String id) {
		if (id == null) {
			throw new NullValueException("Customer cannot be null.", "NVECR1");
		}
		Customer c = customers.get(id.toLowerCase());

		if (c == null) {
			throw new CustomerNotFoundException("Customer with id " + id + "not found", "CNFECR1");
		}
		return c;
	}

	// update customer address
	public static void updateAddress(String id, String newAddress) {
		Customer c = findById(id);
		c.setAddress(newAddress);
		System.out.println("Customer address updated successfully.");
	}

	// view all
	public static void viewAllCustomers() {
		if (customers.isEmpty()) {
			throw new CustomerNotFoundException("No Customer Registered", "CNFECR2");
		}
		for (Customer c : customers.values()) {
			System.out.println(c);
		}
	}
}
