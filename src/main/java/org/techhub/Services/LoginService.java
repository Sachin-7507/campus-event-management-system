package org.techhub.Services;

import org.techhub.Model.LoginModel;

public interface LoginService {
	public boolean isValidLogin(LoginModel model);
	public int getStudentIdByUsername(String username);
	public String getStudentNameByUsername(String username);

}
