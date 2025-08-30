package com.prakash.app.test;

import com.prakash.app.dao.EmpDAO;
import com.prakash.app.dao.impl.EmpDAOImpl;
import com.prakash.app.entity.EmployeeEntity;

public class Main {

	public static void main(String[] args) {
		
		EmpDAO dao = new EmpDAOImpl();
		
		EmployeeEntity entity = new EmployeeEntity();
		entity.setEmpno(101);
		entity.setEname("Jane");
		entity.setSal(4000.0);
		entity.setDeptno(10);
		dao.saveEmp(entity);
		
	}
	
}
