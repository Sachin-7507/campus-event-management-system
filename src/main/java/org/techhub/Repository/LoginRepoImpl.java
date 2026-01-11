package org.techhub.Repository;

import java.sql.ResultSet;

import org.techhub.Model.LoginModel;

import DBConfig.DBInitialize;

public class LoginRepoImpl extends DBInitialize implements LoginRepository{

	@Override
	public boolean isValidLogin(LoginModel model) {
		String role = model.getRole();
		try {
			 if (role.equals("admin")) {
	                return model.getUsername().equals("admin")&& model.getPassword().equals("admin");
	          }
			 
			 else if(role.equalsIgnoreCase("student")) {
				 try {
					 stmt=conn.prepareStatement("select * from student where email=? and contact=?");
					 stmt.setString(1, model.getUsername());
					 stmt.setString(2, model.getPassword());
					 rs=stmt.executeQuery();			
					 if(rs.next()) {
						 return true;
						 
					 }
				 }
				 catch(Exception ex) {
					 System.out.println("Error is "+ex);
				 }
			 }
		}
		catch(Exception ex) {
			System.out.println("Error is"+ex);
		}
		
		return false;
	}

	@Override
	public int getStudentIdByUsername(String username) {
		
		 try {
		         stmt=conn.prepareStatement("SELECT studentid FROM student WHERE email=?");
		      
		        stmt.setString(1, username);

		        rs = stmt.executeQuery();
		        if (rs.next()) {
		        	return rs.getInt(1);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return 0;
	}

	@Override
	public String getStudentNameByUsername(String username) {
		try {
			stmt=conn.prepareStatement("select name from student where email=?");
			stmt.setString(1, username);
			rs=stmt.executeQuery();
			
			if(rs.next()) {
				return rs.getString("name");
			}
		}
		catch(Exception ex) {
			System.out.println("Error is"+ex);
		}
		return null;
	}

}
