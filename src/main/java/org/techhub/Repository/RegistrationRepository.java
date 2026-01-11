package org.techhub.Repository;

import java.util.List;

import org.techhub.Model.MyRegistrationEventModel;
import org.techhub.Model.RegistrationModel;
import org.techhub.Model.StudentModel;

public interface RegistrationRepository {
	public boolean registerStudentToEvent(int studentId, int eventId);
	public List<MyRegistrationEventModel> getRegisteredEvent(int studentid);
	
}
