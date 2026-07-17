package com.dkte;

import java.util.List;

public interface DoctorDao extends AutoCloseable {
	
	int addDoctor(Doctor doc) throws Exception ;
	List<Doctor> forAll() throws Exception;
	Doctor findDocById(int id) throws Exception;
	List<Doctor> findBySpec(String Spec) throws Exception;
	List<Doctor> findByDep(String Dep) throws Exception;
	int updateDoc(Doctor Doc) throws Exception;
	int updateDocFee(int id, double fee) throws Exception;
	int deleteById(int id) throws Exception;
	
	
}
