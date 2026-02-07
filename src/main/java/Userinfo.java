import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/userinfo")
public class Userinfo extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.print("<h2>User Info </h2>");

        out.print("<form method='post' action='displayinfo'>");
        out.print("Name: <input type='text' name='name'><br/><br/>");
        out.print("Email: <input type='email' name='email'><br/><br/>");
        out.print("Age: <input type='number' name='age'><br/><br/>");
        out.print("<input type='submit' value='Login'>");
        out.print("</form>");
    }
}

