package com.qsp.employee_management_system.controller;

import java.util.List;
import java.util.Scanner;

import com.qsp.employee_management_system.dao.EmployeeDao;
import com.qsp.employee_management_system.entity.Employee;

public class EmployeeController {
	public static void main(String[] args) {

		EmployeeDao dao = new EmployeeDao();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("WELCOME-TO-EMPLOYEE-MANAGEMENT-SYSTEM");
			System.out.println("-------------------------------------");

			System.out.println("1.to insert the record");
			System.out.println("2.to update the record");
			System.out.println("3.to delete the record");
			System.out.println("4.to fetch all the employee record");
			System.out.println("5.to fetch the employee based on empid");
			System.out.println("6.to exit from the application");

			System.out.println("Enter your choice");

			int choice = sc.nextInt();

			switch (choice) {

			// insert the data

			case 1: {
				System.out.println("please enter the empid");
				int empid = sc.nextInt();

				System.out.println("please enter your salary");
				Double salary = sc.nextDouble();

				System.out.println("please enter your phone no");
				long phone = sc.nextLong();

				sc.nextLine();
				System.out.println("please enter the name");
				String name = sc.nextLine();
				System.out.println("please enter the email");
				String email = sc.nextLine();

				System.out.println("please enter your gender");
				String gender = sc.next();
				System.out.println("please enter your address");
				String address = sc.next();
				System.out.println("please enter your department");
				String department = sc.next();

				// bind the user data into object form
				Employee emp = new Employee();
				emp.setEmpid(empid);
				emp.setName(name);
				emp.setEmail(email);
				emp.setSalary(salary);
				emp.setGender(gender);
				emp.setAddress(address);
				emp.setDepartment(department);
				emp.setPhone(phone);

				// call dao layer save method to insert the data

				boolean b = dao.saveEmployee(emp);
				if (b) {
					System.out.println("Data is inserted......");
				} else {
					System.out.println("Data is not inserted");
				}
				break;

			}

			// update the data

			case 2: {
				System.out.println("please enter empid");
				int empid = sc.nextInt();
				sc.nextLine();
				System.out.println("please enter the name");
				String name = sc.nextLine();

				boolean b = dao.updateEmployee(empid, name);
				if (b) {
					System.out.println("Data is updated");
				} else {
					System.out.println("Data is not updated");
				}
				break;

			}

			// delete the data
			case 3: {
				System.out.println("please enter the empid");
				int empid = sc.nextInt();
				boolean b = dao.deleteEmployee(empid);
				if (b) {
					System.out.println("Data is deleted");
				} else {
					System.out.println("Empid is not found");
				}
				break;
			}

			// Retrieve the data
			case 4: {
				List<Employee> emp = dao.fetchalldetailsofemployee();
				for (Employee employee : emp) {
					System.out.println("Empid :" + employee.getEmpid());
					System.out.println("Name :" + employee.getName());
					System.out.println("Email :" + employee.getEmail());
					System.out.println("Gender :" + employee.getGender());
					System.out.println("Salary :" + employee.getSalary());
					System.out.println("Address :" + employee.getAddress());
					System.out.println("Department :" + employee.getDepartment());
					System.out.println("Phone :" + employee.getPhone());

					System.out.println("------------------------------------");
				}
				break;
			}

			case 5: {
				System.out.println("Please enter the employee id");
				int empid = sc.nextInt();

				Employee employee = dao.fetchdetailsofemployeeUsingId(empid);

				System.out.println("Empid :" + employee.getEmpid());
				System.out.println("Name :" + employee.getName());
				System.out.println("Email :" + employee.getEmail());
				System.out.println("Gender :" + employee.getGender());
				System.out.println("Salary :" + employee.getSalary());
				System.out.println("Address :" + employee.getAddress());
				System.out.println("Department :" + employee.getDepartment());
				System.out.println("Phone :" + employee.getPhone());

				System.out.println("------------------------------------");

				break;

			}
			default: {
				System.err.println("Your input is invalid try again");
			}
			case 6: {
				System.err.println("Application is closed");
				System.exit(0);

			}
			}

		}

	}

}
