package com.dkte;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDaoImpl implements AppointmentDao{

	private Connection con;
	
	public AppointmentDaoImpl() throws Exception
	{
		con=DbUtil.getConnection();
	}
	
	@Override
	public void close() throws Exception {

		try {
			con.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	 @Override
	    public int bookAppointment(Appointment a) throws Exception {

	        String sql = "INSERT INTO appointment VALUES(?,?,?,?,?,?)";

	        try (PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setInt(1, a.getAppointment());
	            stmt.setInt(2, a.getDoctorId());
	            stmt.setInt(3, a.getPatientId());
	            stmt.setDate(4, a.getAppointmentDate());
	            stmt.setTime(5, a.getAppointmentTime());
	            stmt.setString(6, a.getStatus());

	            return stmt.executeUpdate();
	        }
	    }

	    @Override
	    public List<Appointment> forAll() throws Exception {

	        List<Appointment> list = new ArrayList<>();

	        String sql = "SELECT * FROM appointment";

	        try (PreparedStatement stmt = con.prepareStatement(sql);
	             ResultSet rs = stmt.executeQuery()) {

	            while (rs.next()) {

	                Appointment a = new Appointment();

	                a.setAppointment(rs.getInt("appointment_id"));
	                a.setDoctorId(rs.getInt("doctor_id"));
	                a.setPatientId(rs.getInt("patient_id"));
	                a.setAppointmentDate(rs.getDate("appointment_date"));
	                a.setAppointmentTime(rs.getTime("appointment_time"));
	                a.setStatus(rs.getString("status"));

	                list.add(a);
	            }
	        }

	        return list;
	    }

	    @Override
	    public Appointment findById(int id) throws Exception {

	        String sql = "SELECT * FROM appointment WHERE appointment_id=?";

	        try (PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setInt(1, id);

	            try (ResultSet rs = stmt.executeQuery()) {

	                if (rs.next()) {

	                    Appointment a = new Appointment();

	                    a.setAppointment(rs.getInt("appointment_id"));
		                a.setDoctorId(rs.getInt("doctor_id"));
		                a.setPatientId(rs.getInt("patient_id"));
		                a.setAppointmentDate(rs.getDate("appointment_date"));
		                a.setAppointmentTime(rs.getTime("appointment_time"));
		                a.setStatus(rs.getString("status"));
	                    return a;
	                }
	            }
	        }

	        return null;
	    }

	    @Override
	    public int updateAppointment(Appointment a) throws Exception {

	        String sql = "UPDATE appointment SET doctor_id=?, patient_id=?, appointment_date=?, appointment_time=?, status=? WHERE appointment_id=?";

	        try (PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setInt(1, a.getDoctorId());
	            stmt.setInt(2, a.getPatientId());
	            stmt.setDate(3, a.getAppointmentDate());
	            stmt.setTime(4, a.getAppointmentTime());
	            stmt.setString(5, a.getStatus());
	            stmt.setInt(6, a.getAppointment());

	            return stmt.executeUpdate();
	        }
	    }

	    @Override
	    public int cancelAppointment(int id) throws Exception {

	        String sql = "DELETE FROM appointment WHERE  appointment_id  =?";

	        try (PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setInt(1, id);

	            return stmt.executeUpdate();
	        }
	    }
	
	

	
	
}
