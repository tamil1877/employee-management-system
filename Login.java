package com.employeeRegister;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Login extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id=(String) req.getAttribute("id");
		String email=(String) req.getAttribute("email");
		String password=(String) req.getAttribute("password");
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
	
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/company?user=root&password=Tamil$2004");
			String insert="insert into login1 values(?,?,?)";
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setString(1, id);
			preparedStatement.setString(2, email);
			preparedStatement.setString(3, password);
			int value=preparedStatement.executeUpdate();
			if(value>0) {
				PrintWriter pr=resp.getWriter();
				pr.write("<html><body>");
				pr.write("<h1>Data Inserted..!</h1>");
				pr.write("</body></html>");
				}
			System.out.println(value);
			RequestDispatcher request=req.getRequestDispatcher("/home.html");
	        request.forward(req, resp);
			connection.close();
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}}
	
				

				}


		// TODO Auto-generated method stub
		
	
	

