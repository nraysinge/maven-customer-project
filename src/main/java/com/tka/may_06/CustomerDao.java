package com.tka.may_06;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerDao {

	Connection cn;
	PreparedStatement pst;
	Statement st;
	ResultSet rs;
	String query;

	public int insertCustomer(Customer cust) {
		Connection cn = MyDbConfg.getConnection();
		query = "insert into customer values (?,?,?,?,?)";
		try {
			pst = cn.prepareStatement(query);

			pst.setInt(1, cust.getCid());
			pst.setString(2, cust.getName());
			pst.setInt(3, cust.getAge());
			pst.setString(4, cust.getEmail());
			pst.setDouble(5, cust.getBalance());

			int rows = pst.executeUpdate();
			return rows;

		} catch (Exception e) {
			System.out.println(e);
		}
		return -1;

	}

	public List<Customer> readCustomer() {
		List<Customer> list = new ArrayList<>();
		query = "select * from customer";
		try {
			cn = MyDbConfg.getConnection();
			st = cn.createStatement();
			rs = st.executeQuery(query);
			while (rs.next()) {
				Customer cust = new Customer(rs.getInt("cid"), rs.getString("Name"), rs.getInt("age"),
						rs.getString("email"), rs.getDouble("balance"));
				list.add(cust);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public int updateEmployee(int id, Object newValue, int choice) {
		String columnName = "";
		switch (choice) {
		case 1:
			columnName = "name";
			break;
		case 2:
			columnName = "age";
			break;
		case 3:
			columnName = "email";
			break;
		case 4:
			columnName = "balance";
			break;
		default:
			return 0;
		}
		query = "update customer set  " + columnName + "=? where cid=?";
		int rowsAffected = 0;
		try {
			cn = MyDbConfg.getConnection();
			pst = cn.prepareStatement(query);

			pst.setObject(1, newValue);
			pst.setInt(2, id);

			rowsAffected = pst.executeUpdate();
			System.out.println("Updated");

		} catch (Exception e) {
			System.out.println(e);
		}
		return rowsAffected;
	}

	public int deleteEmployee(Customer emp) {
		int rowAffected = 0;
		query = "delete from customer where cid=?";
		try {
			cn = MyDbConfg.getConnection();
			pst = cn.prepareStatement(query);
			pst.setInt(1, emp.getCid());
			rowAffected = pst.executeUpdate();
		} catch (Exception e) {
			System.out.println(e);
		}
		return rowAffected;
	}
}
