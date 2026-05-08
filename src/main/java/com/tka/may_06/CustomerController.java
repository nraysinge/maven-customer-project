package com.tka.may_06;

import java.util.Scanner;

public class CustomerController {

	// crud
	CustomerService service;
	
	public CustomerController(){
		service = new CustomerService();
	}

	String createCustomer(Customer cust) { //insert
		
	boolean isInserted = service.createCustomer(cust);
		
		if(isInserted) {
			return "Cust register";
		}
		return "Register faild";
	}

	String readCustomer() { // read query
		boolean isDataPresent = service.readCustomer();
		if (isDataPresent) {
			return "cust Detials Found";
		}
		return "cust Details Not Found";
	}

	String updateCustomer(int id, Object newValue, int choice) { // Update query
		boolean isUpdate = service.updateCustomer(id, newValue, choice);
		if (isUpdate) {
			return "cust Update Successful";
		}
		return "cust Update failed";
	}

	String deleteCustomer(Customer cust) { // delete query
		boolean isDelete = service.deleteCustomer(cust);
		if (isDelete) {
			return "cust delete Successful";
		}
		return "cust delete failed! Emp not found in list";
	}
	
	public Customer getRegisterPage() {
		System.out.println("Register Customer Page");
		System.out.println("Enter Details ");
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Cid :- ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Name :- ");
		String name = sc.nextLine();

		System.out.print("Enter age :- ");
		int ag = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter email:- ");
		String email = sc.next();

		System.out.print("Enter balance :- ");
		double bal = sc.nextDouble();
		
		Customer cust = new Customer();
		
		cust.setCid(id);
		cust.setName(name);
		cust.setAge(ag);
		cust.setEmail(email);
		cust.setBalance(bal);
		
		return cust;
	}

}
