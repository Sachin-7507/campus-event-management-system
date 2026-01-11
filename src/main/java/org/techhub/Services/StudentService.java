package org.techhub.Services;


import java.util.List;

import org.techhub.Model.StudentModel;

public interface StudentService {
	public boolean isAddStudent(StudentModel model);
	public List<StudentModel> getAllStudent();
	public StudentModel getMyProfile(String username);
}
