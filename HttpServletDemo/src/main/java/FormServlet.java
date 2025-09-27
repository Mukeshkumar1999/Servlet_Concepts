import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/login")
//-----@webservlet is know as dymanic discripter annotation web.xml file annotation--
// ---if we not use web.xml file we use this annotations---
public class FormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
     res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2>Welcome to Student Portal !!</h2>");
        out.println("<p>upload our all the deatils !!</p>");


    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String name = req.getParameter("name");
        String course = req.getParameter("course");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2>Student Details</h2>");
        out.println("<p>Student name : "+name+" </p>");
        out.println("<p>Student course : "+course+" </p>");

    }
}
