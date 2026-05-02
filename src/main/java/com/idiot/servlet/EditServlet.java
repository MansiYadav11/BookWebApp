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

@WebServlet("/editurl1")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static final String query = "UPDATE BOOKDATA SET BOOKNAME=?,BOOKEDITION=?,BOOKPRICE=? WHERE ID=?";

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");
        
        //get the id of the record
        int id=Integer.parseInt(req.getParameter("id"));
        //getting the edited data we want to update
        String bookName=req.getParameter("bookName");
        String bookEdition=req.getParameter("bookEdition");
        Float bookPrice=Float.parseFloat(req.getParameter("bookPrice"));
        
        try {
            
            // Load jdbc driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Generate connection
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book", "root", "mysql123");
                 PreparedStatement ps = con.prepareStatement(query)) {
            
            	ps.setString(1, bookName);
            	ps.setString(2, bookEdition);
            	ps.setFloat(3, bookPrice);
            	ps.setInt(4, id);
            	int count=ps.executeUpdate();
            	if(count==1) {
            		pw.println("Records unpdated successfully !!");
            	}else {
            		pw.println("Records did not unpdate successfully !!");
            	}
            	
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
        pw.println("<a href='ho.html'>Home</a>");
        pw.println("<br>");
        pw.println("<a href='bookList'>Book List</a>");

    }
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        doGet(req, res);
    }
}
