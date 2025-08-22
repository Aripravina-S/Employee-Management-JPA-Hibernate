package com.ari.edu.EmployeeManagement;

import java.util.List;
import java.util.Scanner;

import com.ari.edu.EmployeeManagement.Dao.DepartmentDao;
import com.ari.edu.EmployeeManagement.Dao.EmployeeDao;
import com.ari.edu.EmployeeManagement.Dao.SalarySlipDao;
import com.ari.edu.EmployeeManagement.Entity.Department;
import com.ari.edu.EmployeeManagement.Entity.Employee;
import com.ari.edu.EmployeeManagement.Entity.SalarySlip;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		DepartmentDao deptDao = new DepartmentDao();
		EmployeeDao empDao = new EmployeeDao();
		SalarySlipDao slipDao = new SalarySlipDao();

		while (true) {
			System.out.println("\n===== Employee Management Menu =====");
			System.out.println("1. Create Department");
			System.out.println("2. Create Employee");
			System.out.println("3. Create Salary Slip");
			System.out.println("4. Assign Employee to Department");
			System.out.println("5. Assign Salary Slip to Employee");
			System.out.println("6. Show All Departments");
			System.out.println("7. Show All Employees");
			System.out.println("8. Show All Salary Slips");
			System.out.println("9. Exit");
			System.out.print("Choose option: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter Department Name: ");
				String dname = sc.next();
				Department d = new Department();
				d.setDname(dname);
				deptDao.createDepartment(d);
				System.out.println("Department created!");
				break;

			case 2:
				System.out.print("Enter Employee Name: ");
				String ename = sc.next();
				System.out.print("Enter Salary: ");
				double salary = sc.nextDouble();
				Employee e = new Employee();
				e.setEname(ename);
				e.setSalary(salary);
				empDao.createEmployee(e);
				System.out.println("Employee created!");
				break;

			case 3:
				System.out.print("Enter Month: ");
				String month = sc.next();
				System.out.print("Enter Amount: ");
				double amount = sc.nextDouble();
				SalarySlip slip = new SalarySlip();
				slip.setMonth(month);
				slip.setAmount(amount);
				slipDao.createSlarySlip(slip);
				System.out.println("Salary Slip created!");
				break;

			case 4:
				System.out.print("Enter Department ID: ");
				int d_id = sc.nextInt();
				System.out.print("Enter Employee ID: ");
				int e_id = sc.nextInt();
				deptDao.assignDepartment(d_id, e_id);
				System.out.println("Employee assigned to Department!");
				break;

			case 5:
				System.out.print("Enter Employee ID: ");
				int eId = sc.nextInt();
				System.out.print("Enter SalarySlip ID: ");
				int sId = sc.nextInt();
				empDao.assignSalarySlip(eId, sId);
				System.out.println("Salary Slip assigned to Employee!");
				break;

			case 6:
				List<Department> depts = deptDao.getAllDepartment();
				depts.forEach(System.out::println);
				break;

			case 7:
				List<Employee> emps = empDao.getAllEmployee();
				emps.forEach(System.out::println);
				break;

			case 8:
				List<SalarySlip> slips = slipDao.getAllSalarySlip();
				slips.forEach(System.out::println);
				break;

			case 9:
				System.out.println("Exiting...");
				sc.close();
				return;

			default:
				System.out.println("Invalid choice!");
			}
		}
	}

}
