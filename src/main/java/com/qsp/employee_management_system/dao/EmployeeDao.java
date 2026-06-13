package com.qsp.employee_management_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qsp.employee_management_system.connection.GetConnection;
import com.qsp.employee_management_system.entity.Employee;

public class EmployeeDao {
	Connection con = GetConnection.getConnectionObject();

	public boolean saveEmployee(Employee emp) {
		try {
			String insertQuery = "insert into employee values(?,?,?,?,?,?,?,?)";
			PreparedStatement pstm = con.prepareStatement(insertQuery);
			pstm.setInt(1, emp.getEmpid());
			pstm.setString(2, emp.getName());
			pstm.setString(3, emp.getEmail());
			pstm.setDouble(4, emp.getSalary());
			pstm.setString(5, emp.getGender());
			pstm.setString(6, emp.getAddress());
			pstm.setString(7, emp.getDepartment());
			pstm.setLong(8, emp.getPhone());

			int rows = pstm.executeUpdate();
			return rows > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	/* design a method to update data into database */

	public boolean updateEmployee(int empid, String name) {

		String updateQuery = "update employee set name=? where empid=?";
		try {
			PreparedStatement pstm = con.prepareStatement(updateQuery);
			pstm.setString(1, name);
			pstm.setInt(2, empid);
			int rows = pstm.executeUpdate();
			return rows > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	/* design a method to record data from database based on empid */

	public boolean deleteEmployee(int empid) {
		String deleteQuery = "delete from employee where empid=?";
		try {
			PreparedStatement pstm = con.prepareStatement(deleteQuery);
			pstm.setInt(1, empid);
			int row = pstm.executeUpdate();
			return row > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	/* Design a method to display all the employee details */

	public List<Employee> fetchalldetailsofemployee() {

		// It returns the list of employee

		List<Employee> listEmp = new ArrayList<Employee>();

		String selectQuery = "select * from employee";
		try {
			PreparedStatement pstm = con.prepareStatement(selectQuery);
			ResultSet res = pstm.executeQuery();
			while (res.next()) {
				// step-1:Fetch record

				int empid = res.getInt("empid");
				String name = res.getString("name");
				String email = res.getString("email");
				double salary = res.getDouble("salary");
				String gender = res.getString("gender");
				String address = res.getString("address");
				String department = res.getString("department");
				long phone = res.getLong("phone");

				// step-2:Bind data into object

				Employee emp = new Employee();
				emp.setEmpid(empid);
				emp.setName(name);
				emp.setEmail(email);
				emp.setSalary(salary);
				emp.setGender(gender);
				emp.setAddress(address);
				emp.setDepartment(department);
				emp.setPhone(phone);

				// step-3:Add every object into list

				listEmp.add(emp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listEmp;
	}

	/* Design a method to retrieve the employee details based on employee id */
	public Employee fetchdetailsofemployeeUsingId(int employeeId) {

		String selectQuery = "select * from employee where empid=?";
		try {
			PreparedStatement pstm = con.prepareStatement(selectQuery);
			pstm.setInt(1, employeeId);
			ResultSet res = pstm.executeQuery();
			if (res.next()) {
				// step-1:Fetch record

				int empid = res.getInt("empid");
				String name = res.getString("name");
				String email = res.getString("email");
				double salary = res.getDouble("salary");
				String gender = res.getString("gender");
				String address = res.getString("address");
				String department = res.getString("department");
				long phone = res.getLong("phone");

				// step-2:Bind data into object

				Employee emp = new Employee();
				emp.setEmpid(empid);
				emp.setName(name);
				emp.setEmail(email);
				emp.setSalary(salary);
				emp.setGender(gender);
				emp.setAddress(address);
				emp.setDepartment(department);
				emp.setPhone(phone);

				// step-3:Add every object into list

				return emp;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

}
