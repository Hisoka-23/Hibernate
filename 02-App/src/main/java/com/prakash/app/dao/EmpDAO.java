package com.prakash.app.dao;

import com.prakash.app.entity.EmployeeEntity;

public interface EmpDAO {
	
	EmployeeEntity saveEmp(EmployeeEntity entity);
	
	EmployeeEntity findEmp(Integer empno);

}
