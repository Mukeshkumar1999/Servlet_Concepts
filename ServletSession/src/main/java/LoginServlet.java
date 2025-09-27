import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h1>Welcome to Student Portal !!</h1>");
        out.println("<p> this is students details page !!</p>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");

        HttpSession session = req.getSession();
        session.setAttribute("userName", name);
        session.setAttribute("email", email);
        System.out.println(name);
        String encodeName = URLEncoder.encode(name, StandardCharsets.UTF_8.toString());
        System.out.println(encodeName);

        Cookie cookie = new Cookie("user",encodeName);
        cookie.setMaxAge(60*60);  // save data 1 hours in cookies..
        res.addCookie(cookie);

          res.sendRedirect("welcome");
    }
}
