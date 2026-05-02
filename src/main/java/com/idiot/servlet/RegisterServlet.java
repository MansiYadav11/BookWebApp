package com.idiot.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final String query = "INSERT INTO BOOKDATA(BOOKNAME, BOOKEDITION, BOOKPRICE) VALUES(?,?,?)";

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");
        
        //get book info
        try {
            String bookName = req.getParameter("bookName");
            String bookEdition = req.getParameter("bookEdition");
            float bookPrice = Float.parseFloat(req.getParameter("bookPrice"));
            
            // Load jdbc driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Generate connection
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/book", "root", "mysql123");
                 PreparedStatement ps = con.prepareStatement(query)) {
                
                ps.setString(1, bookName);
                ps.setString(2, bookEdition);
                ps.setFloat(3, bookPrice);
                int count = ps.executeUpdate();
                
                if (count == 1) {
                    pw.println("<h2 style='color:green'>Record registered successfully!</h2>");
                   
                } else {
                    pw.println("<h2 style='color:red'>Record failed to register!</h2>");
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
        pw.println("<a href='home.html'>Home</a>");
        pw.println("<br>");
        pw.println("<a href='bookList'>Book List</a>");
    }
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        doGet(req, res);
    }
}