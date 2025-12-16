
package siva_practise;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MovieServlet")
public class MovieServlet extends HttpServlet {
	String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
	String DB_URL = "jdbc:mysql://localhost:3306/book";
	String DB_USERNAME = "root";
	String DB_PASSWORD = "root";

	public Connection getcon() throws Exception {
		Class.forName(DB_DRIVER);
		Connection con = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
		if (con != null) {
			System.out.println("Done");
		} else {
			System.out.println("Not done");
		}
		return con;

	}

	private static final long serialVersionUID = 1L;

	public MovieServlet() {
		super();

		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        try (Connection con = getcon();
   		     Statement s = con.createStatement();
   		     ResultSet rs = s.executeQuery("SELECT * FROM movies")) {
        	
        	
   		    StringBuilder movieListRow = new StringBuilder();

   		    while (rs.next()) {
   		    	int movie_id = rs.getInt("movie_id");
   		    	String movie_name = rs.getString("movie_name");
   		    	String genre = rs.getString("genre");
   		    	String release_date = rs.getString("release_date");
   		    	
   		        movieListRow.append("<tr>");
   		        movieListRow.append("<td>").append(movie_id).append("</td>");
   		        movieListRow.append("<td>").append(movie_name).append("</td>");
   		        movieListRow.append("<td>").append(genre).append("</td>");
   		        movieListRow.append("<td>").append(release_date).append("</td>");
   		        

   		        movieListRow.append("</tr>");
   		    }
   		    String responseStr = "<html>"
   		            + "<body>"
   		            + "<h2>Movie List</h2>"
   		            + "<table border='1' cellpadding='5' cellspacing='0'>"
   		            + "<tr>"
   		            + "<th>movie_id</th>"
   		            + "<th>movie_name</th>"
   		            + "<th>genre</th>"
   		            + "<th>release_date</th>"
   		            + "</tr>"
   		            + movieListRow
   		            + "</table>"
   		            + "</body>"
   		            + "</html>";

   		    out.print(responseStr);
		        
		}catch (Exception ex) {
			System.out.println("exception occured");
			ex.printStackTrace();
		}

		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    try (Connection con = getcon()) {

	        String query = "INSERT INTO movie (movie_name, genre, release_date) VALUES (?, ?, ?, ?)";
	        PreparedStatement ps = con.prepareStatement(query);


	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Record inserted successfully!");
	        } else {
	            System.out.println("Insert failed!");
	        }

	        ps.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    doGet(request, response);
	}


}
