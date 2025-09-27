import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false); // don't create session object if already there..
        String name =(session != null) ? (String)session.getAttribute("userName") : "Gest";
        String email =(session != null) ? (String)session.getAttribute("email") : "Not Found Email";
        Cookie[] cookies = req.getCookies();
        String cookieUser = "Gest";
        if(cookies != null){
           for(Cookie c : cookies){
               if(c.getName().equalsIgnoreCase("user")){
                    URLDecoder.decode(c.getValue(), StandardCharsets.UTF_8.toString());

               }

           }
        }

        res.setContentType("text/html");
      PrintWriter out = res.getWriter();
       out.println("<h1>Welcome to Student Login !!</h1>");
       out.println("<p>Your name is :"+name+" !!</p>");
       out.println("<p>Your email is :"+email+" !!</p>");

    }
}
