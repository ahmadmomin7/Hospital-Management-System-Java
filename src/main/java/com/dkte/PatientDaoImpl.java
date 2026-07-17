package com.dkte;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PatientDaoImpl implements PatientDao {

	private Connection con;
	
	public PatientDaoImpl() throws Exception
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
    public int addPatient(Patient pat) throws Exception {

        String sql = "insert into patient values(?,?,?,?,?,?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, pat.getPatientId());
            stmt.setString(2, pat.getPatientName());
            stmt.setInt(3, pat.getAge());
            	stmt.setString(4,pat.getGender());
            stmt.setLong(5, pat.getMobile());
            stmt.setString(6, pat.getAddress());

            return stmt.executeUpdate();
        }
    }

    @Override
    public List<Patient> forAll() throws Exception {

        List<Patient> list = new ArrayList<>();

        String sql = "select * from patient";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Patient p = new Patient();

                p.setPatientId(rs.getInt("patient_id"));
                p.setPatientName(rs.getString("patient_name"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setMobile(rs.getLong("phone"));
                p.setAddress(rs.getString("address"));

                list.add(p);
            }
        }

        return list;
    }

    @Override
    public Patient getPatById(int id) throws Exception {

        String sql = "select * from patient where patient_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Patient p = new Patient();

                    p.setPatientId(rs.getInt("patient_id"));
                    p.setPatientName(rs.getString("patient_name"));
                    p.setAge(rs.getInt("age"));
                    p.setGender(rs.getString("gender"));
                    p.setMobile(rs.getLong("phone"));
                    p.setAddress(rs.getString("address"));

                    return p;
                }
            }
        }

        return null;
    }

    @Override
    public int updatePatient(Patient pat) throws Exception {

        String sql = "update patient set patient_name=?, age=?,gender =?, phone=?, address=? where patient_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, pat.getPatientName());
            stmt.setInt(2, pat.getAge());
            stmt.setString(3,pat.getGender());
            stmt.setLong(4, pat.getMobile());
            stmt.setString(5, pat.getAddress());
            stmt.setInt(6, pat.getPatientId());

            return stmt.executeUpdate();
        }
    }

    @Override
    public int deleteById(int id) throws Exception {

        String sql = "delete from patient where patient_id=?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate();
        }
    }
	

	

}

