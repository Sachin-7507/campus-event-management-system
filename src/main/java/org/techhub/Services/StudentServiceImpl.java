package org.techhub.Services;

import java.util.List;

import org.techhub.Model.StudentModel;
import org.techhub.Repository.StudentRepo;
import org.techhub.Repository.StudentRepoImpl;

public class StudentServiceImpl implements StudentService{

	
	StudentRepo studRepo = new StudentRepoImpl();
	@Override
	public boolean isAddStudent(StudentModel model) {
		// TODO Auto-generated method stub
		return studRepo.isAddStudent(model);
	}
	@Override
	public List<StudentModel> getAllStudent() {
		
		return studRepo.getAllStudent();
	}
	@Override
	public StudentModel getMyProfile(String username) {
		// TODO Auto-generated method stub
		return studRepo.getMyProfile(username);
	}

}
