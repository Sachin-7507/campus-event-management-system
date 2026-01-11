package org.techhub.Repository;

import java.util.List;

import org.techhub.Model.StudentModel;

public interface StudentRepo {
	public boolean isAddStudent(StudentModel model);
	public List<StudentModel> getAllStudent();
	public StudentModel getMyProfile(String username);
}
