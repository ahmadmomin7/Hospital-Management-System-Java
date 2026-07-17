package com.dkte;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao {

	private Connection con;
	
	public DepartmentDaoImpl() throws Exception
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
	public int addDepartment(Department d) throws Exception {
		String sql="insert into department values (?,?)";
		try(PreparedStatement stmt = con.prepareStatement(sql))
		{
			
			stmt.setInt(1,d.getDepartmentId());
			stmt.setString(2,d.getDepartmentName());
			return stmt.executeUpdate();
		}
		
	}

	@Override
	public List<Department> forAll() throws Exception {

	    List<Department> list = new ArrayList<>();

	    String sql = "SELECT * FROM department";

	    try (PreparedStatement stmt = con.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	        while (rs.next()) {

	            Department d = new Department();

	            d.setDepartmentId(rs.getInt("department_id"));
	            d.setDepartmentName(rs.getString("department_name"));

	            list.add(d);
	        }
	    }

	    return list;
	}

	@Override
	public Department getDepartById(int id) throws Exception {
		String sql ="select * from department where department_id= ?";
		try(PreparedStatement stmt = con.prepareStatement(sql))
		{
			stmt.setInt(1, id);
			try(ResultSet rs = stmt.executeQuery())
			{
				while(rs.next())
				{
					Department d = new Department();
					  d.setDepartmentId(rs.getInt("department_id"));
		              d.setDepartmentName(rs.getString("department_name"));
					return d;
				}
			}
		}
		return null;
	}

	@Override
	public int updateDepartment(Department dep) throws Exception {
		String sql = "update department set department_name = ? where department_id = ?";
		try(PreparedStatement stmt =con.prepareStatement(sql))
		{
			stmt.setString(1, dep.getDepartmentName());
			stmt.setInt(2,dep.getDepartmentId());
			
			return stmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		return 0;
	}

	@Override
	public int deleteById(int id) throws Exception {
		String sql ="delete from department where department_id = ?";
		try(PreparedStatement stmt = con.prepareStatement(sql))
		{
			stmt.setInt(1, id);
			return stmt.executeUpdate();
		}
		
	}

	
	
	
	
	
}
