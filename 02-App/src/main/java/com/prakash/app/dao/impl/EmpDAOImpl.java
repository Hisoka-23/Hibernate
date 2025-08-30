package com.prakash.app.dao.impl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.prakash.app.dao.EmpDAO;
import com.prakash.app.entity.EmployeeEntity;

public class EmpDAOImpl implements EmpDAO {
	
	EntityManagerFactory emf;
	
	public EmpDAOImpl() {
		emf = Persistence.createEntityManagerFactory("test");
	}

	@Override
	public EmployeeEntity saveEmp(EmployeeEntity entity) {
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction t = em.getTransaction();
		t.begin();
		
		try {
			em.persist(entity);
			t.commit();
		}catch(Exception e) {
			t.rollback();
		}
		
		return entity;
	}

	@Override
	public EmployeeEntity findEmp(Integer empno) {

		EntityManager em = emf.createEntityManager();
		/*
		 * find() : for early loading
		 * getRefernce() : for
		 */
		EmployeeEntity entity = em.find(EmployeeEntity.class, empno);
		em.close();
		
		return entity;
	}

}
