package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.techhub.Model.StudentModel;
import org.techhub.Services.RegistrationService;
import org.techhub.Services.RegistrationServiceImpl;
import org.techhub.Services.StudentService;
import org.techhub.Services.StudentServiceImpl;
@WebServlet("/myProfile")
public class GetMyProfileServ extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        System.out.println("Session: " + session);

        if (session == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        String username = (String) session.getAttribute("username");
        System.out.println("Username in session: " + username);

        if (username == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        StudentService service = new StudentServiceImpl();
        StudentModel student = service.getMyProfile(username);
       
        request.setAttribute("student", student);

        RequestDispatcher rd = request.getRequestDispatcher("Profile.jsp");
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
