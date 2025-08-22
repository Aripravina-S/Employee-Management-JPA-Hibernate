package com.ari.edu.EmployeeManagement.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class SalarySlip {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int s_id;
	private String month;
	private double amount;
	
	@OneToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	public int getS_id() {
		return s_id;
	}

	public void setS_id(int s_id) {
		this.s_id = s_id;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	@Override
	public String toString() {
		return "SalarySlip [s_id=" + s_id + ", month=" + month + ", amount=" + amount + ", employee=" + employee + "]";
	}
}
