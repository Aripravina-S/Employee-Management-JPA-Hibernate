package com.ari.edu.EmployeeManagement.Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int e_id;
	private String ename;
	private double salary;
	
	@ManyToOne
	@JoinColumn(name = "department_id")
	private Department dept;
	
	@OneToOne(mappedBy = "employee" ,cascade = CascadeType.ALL , fetch = FetchType.EAGER)
	private SalarySlip salarySlip;

	public int getE_id() {
		return e_id;
	}

	public void setE_id(int e_id) {
		this.e_id = e_id;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

	public SalarySlip getSalarySlip() {
		return salarySlip;
	}

	public void setSalarySlip(SalarySlip salarySlip) {
		this.salarySlip = salarySlip;
	}

	@Override
	public String toString() {
		return "Employee [e_id=" + e_id + ", ename=" + ename + ", salary=" + salary + ", dept=" + dept + ", salarySlip="
				+ salarySlip + "]";
	}
}
