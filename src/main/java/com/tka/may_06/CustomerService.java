package com.tka.may_06;

import java.util.List;

public class CustomerService {

	
	CustomerDao dao;
	
	public CustomerService() {
		dao = new CustomerDao();
		
	}
	public boolean createCustomer(Customer cust) {
		int rows = dao.insertCustomer(cust);
		if(rows > 0)
			return true;
		return false;
	}

	public boolean readCustomer() {
		List<Customer> rows = dao.readCustomer();
		if (rows != null && rows.size() > 0)
			return true;
		return false;
	}

	public boolean updateCustomer(int id, Object newValue, int choice) {
		if (id <= 0 || newValue == null) {
			return false;
		}
		int rowsAffected = dao.updateEmployee(id, newValue, choice);
		return rowsAffected > 0;
	}

	public boolean deleteCustomer(Customer cust) {
		if (cust == null || cust.getCid() <= 0) {
			return false;
		}
		int rowsAffected = dao.deleteEmployee(cust);
		return rowsAffected > 0;
	}
	
}
