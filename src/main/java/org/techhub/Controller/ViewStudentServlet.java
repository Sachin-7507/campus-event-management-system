package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.techhub.Model.StudentModel;
import org.techhub.Services.StudentService;
import org.techhub.Services.StudentServiceImpl;


@WebServlet("/viewStudent")
public class ViewStudentServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		StudentService service = new StudentServiceImpl();
		List<StudentModel> list=service.getAllStudent();
		request.setAttribute("studentList", list);
		RequestDispatcher rd=request.getRequestDispatcher("AdminDashboard.jsp");
        rd.forward(request, response);
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
