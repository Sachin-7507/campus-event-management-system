package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.Model.StudentModel;
import org.techhub.Services.StudentService;
import org.techhub.Services.StudentServiceImpl;


@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		 String name = request.getParameter("name");
         String email = request.getParameter("email");
         String dept = request.getParameter("dept");
         String contactStr = request.getParameter("contact");

         int contact = Integer.parseInt(contactStr);

        
         StudentModel student = new StudentModel();
         student.setName(name);
         student.setEmail(email);
         student.setDept(dept);
         student.setContact(contact);

        
         StudentService service = new StudentServiceImpl();
         boolean b = service.isAddStudent(student);
         if (b) {
             request.setAttribute("msg", "success");
         } else {
             request.setAttribute("msg", "fail");
         }
         
         RequestDispatcher rs = request.getRequestDispatcher("AdminDashboard.jsp");
         rs.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
