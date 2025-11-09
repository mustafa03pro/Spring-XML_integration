package com.mustafa.servlets;




import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.mustafa.bean.AdminBean;
import com.mustafa.dao.AdminLoginDao;

@WebServlet("/admin_login")
public class AdminLoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		AdminBean ab = new AdminLoginDao().login(request.getParameter("aname"),request.getParameter("pword"));
	}

}
