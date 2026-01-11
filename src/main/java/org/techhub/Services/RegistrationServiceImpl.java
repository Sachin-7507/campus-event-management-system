package org.techhub.Services;

import java.util.List;

import org.techhub.Model.MyRegistrationEventModel;
import org.techhub.Model.RegistrationModel;
import org.techhub.Model.StudentModel;
import org.techhub.Repository.RegistrationRepoImpl;
import org.techhub.Repository.RegistrationRepository;

public class RegistrationServiceImpl implements RegistrationService{

	
	RegistrationRepository regRepo = new RegistrationRepoImpl();
	@Override
	public boolean registerStudentToEvent(int studentId, int eventId) {
		// TODO Auto-generated method stub
		return regRepo.registerStudentToEvent(studentId, eventId);
	}
	@Override
	public List<MyRegistrationEventModel> getRegisteredEvent(int studentid) {
		// TODO Auto-generated method stub
		return regRepo.getRegisteredEvent(studentid);
	}

	
	

}
