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

@WebServlet("/editScreen")
public class EditScreenServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static final String query = "SELECT BOOKNAME,BOOKEDITION,BOOKPRICE FROM BOOKDATA WHERE ID=?";

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");
        
        //get the id of the record
        int id=Integer.parseInt(req.getParameter("id"));
        
        try {
            
            // Load jdbc driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Generate connection
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book", "root", "mysql123");
                 PreparedStatement ps = con.prepareStatement(query)) {
            	ps.setInt(1,id);
            	ResultSet rs=ps.executeQuery();
            	rs.next();
            	pw.println("<form action='editurl1?id="+id+ "'method='post'>");
            	pw.println("<table align='center'>");
            	pw.println("<tr>");
            	pw.println("<td>Book Name</td>");
            	pw.println("<td><input type='text' name='bookName' value='"+rs.getString(1)+"'></td>");
            	pw.println("</tr>");
            	pw.println("<tr>");
            	pw.println("<td>Book Edition</td>");
            	pw.println("<td><input type='text' name='bookEdition' value='"+rs.getString(2)+"'></td>");
            	pw.println("</tr>");
            	pw.println("<tr>");
            	pw.println("<td>Book Price</td>");
            	pw.println("<td><input type='text' name='bookPrice' value='"+rs.getFloat(3)+"'></td>");
            	pw.println("</tr>");
            	pw.println("<tr>");
            	pw.println("<td><input type='submit' value='Edit'></td>");
            	pw.println("<td><input type='reset' value='Cancel'></td>");
              	pw.println("</tr");
            	pw.println("</table>");
            	pw.println("</from>");
            	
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
