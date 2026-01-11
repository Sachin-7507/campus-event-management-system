package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.Model.LoginModel;
import org.techhub.Services.LoginService;
import org.techhub.Services.LoginServiceImpl;

@WebServlet("/login")
public class LoginServ extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		String username=request.getParameter("username");
		String password=request.getParameter("password");
		String role=request.getParameter("role");
		
		LoginModel model = new LoginModel();
		model.setUsername(username);
		model.setPassword(password);
		model.setRole(role);
		
		LoginService logservice = new LoginServiceImpl();
		boolean b=logservice.isValidLogin(model);
		if(b) {
			
			 HttpSession session = request.getSession();
	            session.setAttribute("username", username);
	            session.setAttribute("role", role);
			if(role.equalsIgnoreCase("admin")) {
				RequestDispatcher rd=request.getRequestDispatcher("AdminDashboard.jsp");
				rd.forward(request, response);
			}
			else if(role.equalsIgnoreCase("student")) {
				
				int studentId = logservice.getStudentIdByUsername(username);
				System.out.println("id is"+studentId);
		        session.setAttribute("studentId", studentId);
		        
		        String studentName = logservice.getStudentNameByUsername(username);
		        session.setAttribute("studentName", studentName);
		        
		        
		        RequestDispatcher rd=request.getRequestDispatcher("StudentDashboard.jsp");
				rd.forward(request, response);
				}
			else {
				out.println("Invalid Login.");
			}
		}	
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
