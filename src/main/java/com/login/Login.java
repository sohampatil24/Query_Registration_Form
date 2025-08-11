package com.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


import java.io.IOException;



@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
	public Login() {
		super();
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      
    }
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String uname = request.getParameter("uname");
		String pass = request.getParameter("pass");
		
		System.out.println("Login attempt - Username: " + uname + ", Password: " + pass);
		
		LoginDao dao = new LoginDao();
		boolean loginResult = dao.check(uname, pass);
		System.out.println("Login result: " + loginResult);
		
		if(loginResult)
		{
			HttpSession session = request.getSession();
			session.setAttribute("username", uname);
			System.out.println("Login successful, redirecting to welcome.jsp");
			response.sendRedirect("welcome.jsp");
			
		}
		
		else
		{
			System.out.println("Login failed, redirecting to login.jsp");
			response.sendRedirect("login.jsp");
			
		}
		

	}
}	


