package com.dkte;

import java.util.List;

public interface PatientDao extends AutoCloseable{

	int addPatient(Patient pat) throws Exception ;
	List<Patient> forAll() throws Exception;
	Patient getPatById(int id) throws Exception;
	int updatePatient(Patient pat) throws Exception;
	int deleteById(int id) throws Exception;
	
}
