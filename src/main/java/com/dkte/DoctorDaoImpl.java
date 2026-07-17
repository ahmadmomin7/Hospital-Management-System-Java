package com.dkte;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DoctorDaoImpl implements DoctorDao{

	private Connection con;
	public DoctorDaoImpl() throws Exception
	{
		con=DbUtil.getConnection();
	}
	
	
	@Override
	public void close() throws Exception {
		try 
		{
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
    public int addDoctor(Doctor doc) throws Exception {

        String sql = "INSERT INTO doctor VALUES(?,?,?,?,?,?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, doc.getDoctorId());
            stmt.setString(2, doc.getDoctorName());
            stmt.setString(3, doc.getSpecialization());
            stmt.setInt(4, doc.getExperience());
            stmt.setDouble(5, doc.getConsultantFee());
            stmt.setInt(6, doc.getDepartmentId());

            return stmt.executeUpdate();
        }
    }

    @Override
    public List<Doctor> forAll() throws Exception {

        List<Doctor> list = new ArrayList<>();

        String sql = "SELECT * FROM doctor";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Doctor d = new Doctor();

                d.setDoctorId(rs.getInt("doctor_id"));
                d.setDoctorName(rs.getString("doctor_name"));
                d.setSpecialization(rs.getString("specialization"));
                d.setExperience(rs.getInt("experience"));
                d.setConsultantFee(rs.getDouble("consultation_fee"));
                d.setDepartmentId(rs.getInt("department_id"));

                list.add(d);
            }
        }

        return list;
    }

    @Override
    public Doctor findDocById(int id) throws Exception {

        String sql = "SELECT * FROM doctor WHERE doctor_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Doctor d = new Doctor();

                    d.setDoctorId(rs.getInt("doctor_id"));
                    d.setDoctorName(rs.getString("doctor_name"));
                    d.setSpecialization(rs.getString("specialization"));
                    d.setExperience(rs.getInt("experience"));
                    d.setConsultantFee(rs.getDouble("consultation_fee"));
                    d.setDepartmentId(rs.getInt("department_id"));

                    return d;
                }
            }
        }

        return null;
    }

    @Override
    public List<Doctor> findBySpec(String spec) throws Exception {

        List<Doctor> list = new ArrayList<>();

        String sql = "SELECT * FROM doctor WHERE specialization=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, spec);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Doctor d = new Doctor();


                    d.setDoctorId(rs.getInt("doctor_id"));
                    d.setDoctorName(rs.getString("doctor_name"));
                    d.setSpecialization(rs.getString("specialization"));
                    d.setExperience(rs.getInt("experience"));
                    d.setConsultantFee(rs.getDouble("consultation_fee"));
                    d.setDepartmentId(rs.getInt("department_id"));


                    list.add(d);
                }
            }
        }

        return list;
    }

    @Override
    public List<Doctor> findByDep(String dep) throws Exception {

        List<Doctor> list = new ArrayList<>();

        String sql = "SELECT * FROM doctor WHERE department_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, Integer.parseInt(dep));

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Doctor d = new Doctor();


                    d.setDoctorId(rs.getInt("doctor_id"));
                    d.setDoctorName(rs.getString("doctor_name"));
                    d.setSpecialization(rs.getString("specialization"));
                    d.setExperience(rs.getInt("experience"));
                    d.setConsultantFee(rs.getDouble("consultation_fee"));
                    d.setDepartmentId(rs.getInt("department_id"));

                    list.add(d);
                }
            }
        }

        return list;
    }

    @Override
    public int updateDoc(Doctor doc) throws Exception {

        String sql = "UPDATE doctor SET doctor_name=?, specialization=?, experience=?, consultation_fee=?, department_id=? WHERE doctor_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, doc.getDoctorName());
            stmt.setString(2, doc.getSpecialization());
            stmt.setInt(3, doc.getExperience());
            stmt.setDouble(4, doc.getConsultantFee());
            stmt.setInt(5, doc.getDepartmentId());
            stmt.setInt(6, doc.getDoctorId());

            return stmt.executeUpdate();
        }
    }

    @Override
    public int updateDocFee(int id, double fee) throws Exception {

        String sql = "UPDATE doctor SET consultation_fee=? WHERE doctor_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setDouble(1, fee);
            stmt.setInt(2, id);

            return stmt.executeUpdate();
        }
    }

    @Override
    public int deleteById(int id) throws Exception {

        String sql = "DELETE FROM doctor WHERE doctor_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate();
        }
    }

	

}
