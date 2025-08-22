package com.ari.edu.EmployeeManagement.Dao;

import java.util.List;

import com.ari.edu.EmployeeManagement.Entity.Employee;
import com.ari.edu.EmployeeManagement.Entity.SalarySlip;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EmployeeDao {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("pu");

	public void createEmployee(Employee emp) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			em.persist(emp);
			tc.commit();
		} catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
		} finally {
			em.close();
		}
	}

	public Employee getEmployeeById(int id) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.find(Employee.class, id);
		} finally {
			em.close();
		}
	}

	public List<Employee> getAllEmployee() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("select e from Employee e", Employee.class).getResultList();
		} finally {
			em.close();
		}
	}

	public void updateEmployee(Employee emp) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			em.merge(emp);
			tc.commit();
		} catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
		} finally {
			em.close();
		}
	}
	
	public void deleteEmployee(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			Employee emp = em.find(Employee.class, id);
			if(emp != null) {
				em.remove(emp);
			}
			tc.commit();
		}catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
		} finally {
			em.close();
		}
	}
	
	public void assignSalarySlip(int e_id, int s_id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			Employee e = em.find(Employee.class, e_id);
			SalarySlip s = em.find(SalarySlip.class, s_id);
			if(e != null && s != null) {
				e.setSalarySlip(s);
				s.setEmployee(e);
				
				em.merge(s);
			}
			tc.commit();
		}catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
		} finally {
			em.close();
		}
		}
	}

