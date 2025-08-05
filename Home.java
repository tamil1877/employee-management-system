package com.employeeRegister;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/loginform")
public class Home extends HttpServlet {
	private Connection connection;

	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
		String id = req.getParameter("id");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/company?user=root&password=Tamil$2004");
			String retrive = "select * from login1 where empid=?";
			PreparedStatement preparedStatement = connection.prepareStatement(retrive);
			preparedStatement.setString(1, "empid");
			ResultSet ps = preparedStatement.executeQuery();
			while (ps.next()) {
				String id1 = ps.getString("empid");
				String email1 = ps.getString("email");
				String password1 = ps.getString("password");}
		
			
		if
		(id.equals("id") &&email.equals("email")&&password.equals("password")) {
			PrintWriter pr=resp.getWriter();
			pr.write("<html><body>");
			pr.write("<h1>login sucessfully..!</h1>");
			pr.write("</body></html>");
		}
		else {
			PrintWriter pr=resp.getWriter();
			pr.write("<html><body>");
			pr.write("<h1>please enter valid detail</h1>");
			pr.write("</body></html>");
			
		}
			
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
}
}

