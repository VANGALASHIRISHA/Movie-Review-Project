package Movies;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Movies WHERE id=?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            // Start HTML output
            pw.println("<!DOCTYPE html>");
            pw.println("<html>");
            pw.println("<head>");
            pw.println("<meta charset='UTF-8'>");
            pw.println("<title>Delete Movie</title>");
            pw.println("<link rel='stylesheet' href='style.css'>"); // <-- LINK CSS HERE
            pw.println("</head>");
            pw.println("<body>");
            
            pw.println("<div class='container'>"); // wrapper for styling

            if (rows > 0) {
                pw.println("<h2>Movie Deleted Successfully</h2>");
            } else {
                pw.println("<h2>Record Not Found</h2>");
            }
            pw.println("<a class='back-link' href='ViewServlet'>Back to Movie List</a>");

            pw.println("</div>"); // end container
            pw.println("</body>");
            pw.println("</html>");

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}
