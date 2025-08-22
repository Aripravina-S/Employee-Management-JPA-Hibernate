package com.ari.edu.EmployeeManagement.Dao;

import java.util.List;

import com.ari.edu.EmployeeManagement.Entity.Department;
import com.ari.edu.EmployeeManagement.Entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DepartmentDao {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("pu");

	public void createDepartment(Department d) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			em.persist(d);
			tc.commit();
		} catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	public Department getDepartmentById(int id) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.find(Department.class, id);
		} finally {
			em.close();
		}
	}

	public List<Department> getAllDepartment() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("select d from Department d", Department.class).getResultList();
		} finally {
			em.close();
		}
	}

	public void updateDepartment(Department d) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			em.merge(d);
			tc.commit();
		} catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}
	
	public void deleteDeparment(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			Department d = em.find(Department.class, id);
			if(d != null) {
				em.remove(d);
			}
			tc.commit();
		}catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}
	
	public void assignDepartment(int d_id, int e_id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			
			Department d = em.find(Department.class, d_id);
			Employee e = em.find(Employee.class, e_id);
			
			if(d != null && e != null) {
				d.getEmp().add(e);
				e.setDept(d);
				
				em.merge(e);
			}
			tc.commit();
		}catch (Exception e) {
			if (tc.isActive()) {
				tc.rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}
}
