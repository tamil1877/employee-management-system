package com.employeeRegister;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/employeeRegister")
	
public class Employeeregister extends HttpServlet {
		protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			String id = req.getParameter("id");
			String name = req.getParameter("name");
			String email = req.getParameter("email");
			String password = req.getParameter("password");
			String phoneno = req.getParameter("phoneno");
			String age = req.getParameter("age");
		
        //		System.out.println(id+name+email+password+phoneno+age);

			try {
				
				Class.forName("com.mysql.cj.jdbc.Driver");
		
				Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/company?user=root&password=Tamil$2004");
				String insert="insert into employee2 values(?,?,?,?,?,?)";
				PreparedStatement preparedStatement=connection.prepareStatement(insert);
				preparedStatement.setString(1, id);
				preparedStatement.setString(2, name);
				preparedStatement.setString(3, email);
				preparedStatement.setString(4, password);
				preparedStatement.setString(5, phoneno);
				preparedStatement.setString(6,age);
				int value=preparedStatement.executeUpdate();
				
				
				req.setAttribute("id", id);	
		        req.setAttribute("email", email);
		        req.setAttribute("password", password);
		        RequestDispatcher request=req.getRequestDispatcher("/login");
		        request.forward(req, resp);
		        
		        if(value>0) {
					PrintWriter pr=resp.getWriter();
					pr.write("<html><body>");
					pr.write("<h1>Data Inserted..!</h1>");
					pr.write("</body></html>");
					}
				System.out.println(value);
				connection.close();
				
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
}
		

