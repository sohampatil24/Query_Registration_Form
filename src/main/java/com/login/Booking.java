package com.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Booking")
public class Booking extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    public Booking() {
        super();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("booking.jsp");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");
        
        if(username == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String phone = request.getParameter("phone");
        String location = request.getParameter("location");
        String cropType = request.getParameter("cropType");
        String problemType = request.getParameter("problemType");
        String description = request.getParameter("description");
        
        BookingDao dao = new BookingDao();
        boolean success = dao.saveBooking(username, phone, location, cropType, problemType, description);
        
        if(success) {
            request.setAttribute("message", "Booking submitted successfully! Expert will contact you soon.");
            request.setAttribute("messageType", "success");
        } else {
            request.setAttribute("message", "Error submitting booking. Please try again.");
            request.setAttribute("messageType", "error");
        }
        
        request.getRequestDispatcher("booking.jsp").forward(request, response);
    }
}
