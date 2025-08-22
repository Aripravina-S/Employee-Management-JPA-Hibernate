package com.ari.edu.EmployeeManagement.Dao;

import java.util.List;

import com.ari.edu.EmployeeManagement.Entity.SalarySlip;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SalarySlipDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("pu");

	public void createSlarySlip(SalarySlip ss) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			em.persist(ss);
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

	public SalarySlip getSalarySlipById(int id) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.find(SalarySlip.class, id);
		} finally {
			em.close();
		}
	}

	public List<SalarySlip> getAllSalarySlip() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("select ss from SalarySlip ss", SalarySlip.class).getResultList();
		} finally {
			em.close();
		}
	}

	public void updateSalarySlip(SalarySlip ss) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			em.merge(ss);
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
	
	public void deleteSalarySlip(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tc = em.getTransaction();
		try {
			tc.begin();
			SalarySlip ss = em.find(SalarySlip.class, id);
			if(ss != null) {
				em.remove(ss);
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
