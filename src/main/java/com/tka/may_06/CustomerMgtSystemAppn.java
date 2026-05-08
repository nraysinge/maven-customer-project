package com.tka.may_06;

import java.util.List;
import java.util.Scanner;

public class CustomerMgtSystemAppn {

public static void main(String[] args) {
	
	CustomerController custCon = new CustomerController();
	
	CustomerDao empDao = new CustomerDao();

	Scanner sc = new Scanner(System.in);

	// --www.empmsgtsy.com/ index page > home > login > ... > profile > logout
	System.out.println("1> Signup \n2> ViewCust \n3> UpdateCust \n4> Delete Emp \n5> Logout");

	// console based appn -->
	boolean running = true;
	while (running) {
		System.out.print("Enter your choice :- ");
		int ch = sc.nextInt();

		switch (ch) {
		case 1:
			Customer cust1 = custCon.getRegisterPage();
			String msg = custCon.createCustomer(cust1);
			System.out.println(msg);
			break;

		case 2:
			List<Customer> list = empDao.readCustomer();
			for (Customer c : list) {
				System.out.println(c.getCid() + " " + c.getName() + " " + c.getBalance());
			}
			String msg2 = custCon.readCustomer();
			System.out.println(msg2);
			break;

		case 3:
			System.out.print("Enter Emp id to Update:- ");
			int ch3 = sc.nextInt();
			System.out.println("1. Name\n2. Age\n3. Email\n4. Balance");
			System.out.print("Enter the choise :- ");
			int choice = sc.nextInt();
			sc.nextLine();

			Object val = null;
			System.out.print("Enter New Value: ");
			if (choice == 1 || choice == 3)
				val = sc.nextLine();
			else if (choice == 2)
				val = sc.nextInt();
			else if (choice == 4)
				val = sc.nextDouble();

			String msg3 = custCon.updateCustomer(ch3, val, choice);
			System.out.println(msg3);
			break;

		case 4:
			System.out.print("Enter Cust id to delete emp:- ");
			int ch2 = sc.nextInt();
			Customer cust3 = new Customer();
			cust3.setCid(ch2);
			String msg4 = custCon.deleteCustomer(cust3);
			System.out.println(msg4);
			break;

		case 5:
			running = false;
			System.out.println("Thank you for visit");
			break;

		default:
			System.out.println("Invalid choice! Please try again.");
		}
	}
}
	
}
