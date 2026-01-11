package org.techhub.Services;

import java.util.List;

import org.techhub.Model.MyRegistrationEventModel;
import org.techhub.Model.RegistrationModel;
import org.techhub.Model.StudentModel;

public interface RegistrationService {
	public boolean registerStudentToEvent(int studentId, int eventId);
	public List<MyRegistrationEventModel> getRegisteredEvent(int studentid);
}
