package com.dkte;
import java.util.List;
public interface AppointmentDao extends AutoCloseable {

	List<Appointment> forAll() throws Exception;
	int bookAppointment(Appointment a) throws Exception;
	Appointment findById(int id) throws Exception;
	int updateAppointment(Appointment a) throws Exception;
	int cancelAppointment(int id) throws Exception ;
}
