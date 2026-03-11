package Movies;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // HTML structure with external CSS
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Movie List</title>");
        out.println("<link rel='stylesheet' href='style.css'>"); // Link to external CSS
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>"); // Optional wrapper

        out.println("<h1 class='page-title'>Movie List</h1>");

        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Movies ORDER BY id");

            out.println("<table class='movie-table'>");
            out.println("<thead>");
            out.println("<tr><th>ID</th><th>Title</th><th>Genre</th><th>Rating</th><th>Actions</th></tr>");
            out.println("</thead>");
            out.println("<tbody>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("tittle") + "</td>");
                out.println("<td>" + rs.getString("genre") + "</td>");
                out.println("<td>" + rs.getDouble("rating") + "</td>");
                out.println("<td>"
                        + "<a class='edit-btn' href='EditServlet?id=" + rs.getInt("id") + "'>Edit</a> | "
                        + "<a class='delete-btn' href='DeleteServlet?id=" + rs.getInt("id") + "'>Delete</a>"
                        + "</td>");
                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");

            out.println("<br><a class='add-btn' href='index.html'>Add New Movie</a>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p class='error'>Error: " + e.getMessage() + "</p>");
        }

        out.println("</div>"); // container end
        out.println("</body>");
        out.println("</html>");
    }
}
