package com.dkte;

import java.util.List;

public interface DepartmentDao extends AutoCloseable {

	int addDepartment(Department d) throws Exception ; 
	List<Department> forAll() throws Exception;
	Department getDepartById(int id) throws Exception;
	int updateDepartment(Department dep) throws Exception;
	int deleteById(int id) throws Exception ;
	
}
