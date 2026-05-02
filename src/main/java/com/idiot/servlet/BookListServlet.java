package com.idiot.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookList")
public class BookListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static final String query = "SELECT ID,BOOKNAME,BOOKEDITION,BOOKPRICE FROM BOOKDATA";

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");
        
        try {
            
            // Load jdbc driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Generate connection
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book", "root", "mysql123");
                 PreparedStatement ps = con.prepareStatement(query)) {
            	ResultSet rs=ps.executeQuery();
            	
            	//create table 
            	pw.println("<table border='1' align='center'>");
            	pw.println("<tr>");
            	pw.println("<th>Book Id</th>");
            	pw.println("<th>Book Name</th>");
            	pw.println("<th>Book Edition</th>");
            	pw.println("<th>Book Price</th>");
            	pw.println("<th>Edit</th>");
            	pw.println("<th>Delete</th>");
            	pw.println("</tr>");
            	
            	
            	while(rs.next()) {
            		pw.println("<tr>");
                	pw.println("<td>"+rs.getInt(1)+"</td>");
                	pw.println("<td>"+rs.getString(2)+"</td>");
                	pw.println("<td>"+rs.getString(3)+"</td>");
                	pw.println("<td>"+rs.getFloat(4)+"</td>");
                	pw.println("<td><a href='editScreen?id="+rs.getInt(1)+"'>Edit</a></td>");
                	pw.println("<td><a href='deleteurl?id="+rs.getInt(1)+"'>Delete</a></td>");
                	pw.println("</tr>");
            	}
            	pw.println("</table>");
            }
        } catch (NumberFormatException e) {
            pw.println("<h2 style='color:red'>Invalid price format! Please enter a valid number.</h2>");
        } catch (ClassNotFoundException cnf) {
            pw.println("<h2 style='color:red'>MySQL Driver not found! " + cnf.getMessage() + "</h2>");
            cnf.printStackTrace();
        } catch (SQLException e) {
            pw.println("<h2 style='color:red'>Database error: " + e.getMessage() + "</h2>");
            e.printStackTrace();
        } catch (Exception e) {
            pw.println("<h2 style='color:red'>Error: " + e.getMessage() + "</h2>");
            e.printStackTrace();
        }
        pw.println("<a href='home.html'>Home</a>");
    }
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        doGet(req, res);
    }
}
