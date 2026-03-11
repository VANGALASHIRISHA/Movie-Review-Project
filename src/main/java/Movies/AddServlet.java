package Movies;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddServlet")
public class AddServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        String tittle = request.getParameter("tittle");
        String genre = request.getParameter("genre");
        String rt = request.getParameter("rating");
        double rating = Double.parseDouble(rt);

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Movies(tittle, genre, rating) VALUES (?, ?, ?)"
            );
            ps.setString(1, tittle);
            ps.setString(2, genre);
            ps.setDouble(3, rating);
            ps.executeUpdate();

            // Start HTML output
            pw.println("<!DOCTYPE html>");
            pw.println("<html>");
            pw.println("<head>");
            pw.println("<meta charset='UTF-8'>");
            pw.println("<title>Movie Added</title>");
            pw.println("<link rel='stylesheet' href='style.css'>"); // <-- LINK CSS HERE
            pw.println("</head>");
            pw.println("<body>");
            
            // Wrap content in a container for styling
            pw.println("<div class='container'>");

            pw.println("<h2>Movie Added Successfully</h2>");
            pw.println("<a class='back-link' href='ViewServlet'>View Movie List</a>");  

            pw.println("</div>"); // end container
            pw.println("</body>");
            pw.println("</html>");

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}
