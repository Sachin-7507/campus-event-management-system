package org.techhub.Repository;

import java.util.ArrayList;
import java.util.List;

import org.techhub.Model.StudentModel;

import DBConfig.DBInitialize;

public class StudentRepoImpl extends DBInitialize implements StudentRepo{

	@Override
	public boolean isAddStudent(StudentModel model) {
		try {
            stmt = conn.prepareStatement("INSERT INTO student (name, email, department, contact) VALUES (?,?,?,?)");
            stmt.setString(1, model.getName());
            stmt.setString(2, model.getEmail());
            stmt.setString(3, model.getDept());
            stmt.setInt(4, model.getContact());
            int value = stmt.executeUpdate();
            return value > 0 ? true : false;
        } catch (Exception ex) {
            System.out.println("Error is " + ex);
        }
        return false;
	}

	@Override
	public List<StudentModel> getAllStudent() {
		List<StudentModel> list = new ArrayList<>();
        try {
            stmt = conn.prepareStatement("SELECT * FROM student");
            rs = stmt.executeQuery();
            while (rs.next()) {
                StudentModel model = new StudentModel();
                model.setStudentId(rs.getInt("studentid"));
                model.setName(rs.getString("name"));
                model.setEmail(rs.getString("email"));
                model.setDept(rs.getString("department"));
                model.setContact(rs.getInt("contact"));
                list.add(model);
            }
        } catch (Exception ex) {
            System.out.println("Error is " + ex);
        }
        return list;
	}

	@Override
	public StudentModel getMyProfile(String username) {

		try {
			stmt = conn.prepareStatement("SELECT * FROM student WHERE email=?");
			stmt.setString(1, username);
			rs = stmt.executeQuery();
			if (rs.next()) {
				StudentModel model = new StudentModel();
				model.setStudentId(rs.getInt("studentid"));
				model.setName(rs.getString("name"));
				model.setEmail(rs.getString("email"));
				model.setDept(rs.getString("department"));
				model.setContact(rs.getInt("contact"));
				return model;
			}
		} catch (Exception ex) {
			System.out.println("Error is " + ex);
		}
		return null;
	}

}
