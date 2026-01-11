package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import org.techhub.Model.EventModel;
import org.techhub.Services.EventService;
import org.techhub.Services.EventServiceImpl;

@WebServlet("/finalUpdateEvent")
public class FinalUpdateEvent extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int eventid = Integer.parseInt(request.getParameter("eventid"));
        String name = request.getParameter("name");
        String eventdate = request.getParameter("eventdate");
        String venue = request.getParameter("venue");
        int capacity = Integer.parseInt(request.getParameter("capacity"));

        EventModel model = new EventModel();
        model.setEventid(eventid);
        model.setName(name);
        model.setEventdate(eventdate);
        model.setVenue(venue);
        model.setCapacity(capacity);

        EventService service = new EventServiceImpl();
        boolean updated = service.updateEvent(model);

        if (updated) {
            // redirect to view events
            response.sendRedirect("viewEvents");
        } else {
            response.getWriter().println("<h2>Event Not Updated</h2>");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
