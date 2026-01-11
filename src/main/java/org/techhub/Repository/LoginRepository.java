package org.techhub.Repository;

import org.techhub.Model.LoginModel;

public interface LoginRepository {
	public boolean isValidLogin(LoginModel model);
	public int getStudentIdByUsername(String username);
	public String getStudentNameByUsername(String username);

}
