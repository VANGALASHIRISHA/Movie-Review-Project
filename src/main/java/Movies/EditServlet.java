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
import java.sql.ResultSet;

@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();
        String idParam = request.getParameter("id");
        int id = Integer.parseInt(idParam);

        // HTML structure with CSS
        pw.println("<!DOCTYPE html>");
        pw.println("<html lang='en'>");
        pw.println("<head>");
        pw.println("<meta charset='UTF-8'>");
        pw.println("<title>Edit Movie</title>");
        pw.println("<link rel='stylesheet' href='style.css'>"); // External CSS
        pw.println("</head>");
        pw.println("<body>");
        pw.println("<div class='container'>");

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Movies WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                pw.println("<h2 class='page-title'>Edit Movie</h2>");
                pw.println("<form method='post' class='movie-form'>");
                pw.println("<p>Title: <input type='text' name='tittle' value='" + rs.getString("tittle") + "'/></p>");
                pw.println("<p>Genre: <input type='text' name='genre' value='" + rs.getString("genre") + "'/></p>");
                pw.println("<p>Rating: <input type='text' name='rating' value='" + rs.getDouble("rating") + "'/></p>");
                pw.println("<input type='hidden' name='id' value='" + id + "'/>");
                pw.println("<p><input type='submit' value='Update Movie' class='submit-btn'></p>");
                pw.println("</form>");
            } else {
                pw.println("<p class='error'>Movie not found</p>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<p class='error'>Error: " + e.getMessage() + "</p>");
        }

        pw.println("<br><a class='back-btn' href='ViewServlet'>Back to Movie List</a>");
        pw.println("</div>"); // container end
        pw.println("</body>");
        pw.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        int id = Integer.parseInt(request.getParameter("id"));
        PrintWriter pw = response.getWriter();
        String tittle = request.getParameter("tittle");
        String genre = request.getParameter("genre");
        double rating = Double.parseDouble(request.getParameter("rating"));

        pw.println("<!DOCTYPE html>");
        pw.println("<html lang='en'>");
        pw.println("<head>");
        pw.println("<meta charset='UTF-8'>");
        pw.println("<title>Update Movie</title>");
        pw.println("<link rel='stylesheet' href='style.css'>"); // External CSS
        pw.println("</head>");
        pw.println("<body>");
        pw.println("<div class='container'>");

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Movies SET tittle=?, genre=?, rating=? WHERE id=?");
            ps.setString(1, tittle);
            ps.setString(2, genre);
            ps.setDouble(3, rating);
            ps.setInt(4, id);
            ps.executeUpdate();

            pw.println("<h2 class='success-msg'>Movie Updated Successfully</h2>");
            pw.println("<a class='back-btn' href='ViewServlet'>Back to Movie List</a>");
        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<p class='error'>Error: " + e.getMessage() + "</p>");
        }

        pw.println("</div>");
        pw.println("</body>");
        pw.println("</html>");
    }
}
