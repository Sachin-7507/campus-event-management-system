package org.techhub.Services;

import org.techhub.Model.LoginModel;
import org.techhub.Repository.LoginRepoImpl;
import org.techhub.Repository.LoginRepository;

public class LoginServiceImpl implements LoginService{

	LoginRepository logRepo = new LoginRepoImpl();
	@Override
	public boolean isValidLogin(LoginModel model) {
		// TODO Auto-generated method stub
		return logRepo.isValidLogin(model);
	}
	@Override
	public int getStudentIdByUsername(String username) {
		// TODO Auto-generated method stub
		return logRepo.getStudentIdByUsername(username);
	}
	@Override
	public String getStudentNameByUsername(String username) {
		// TODO Auto-generated method stub
		return logRepo.getStudentNameByUsername(username);
	}

}
