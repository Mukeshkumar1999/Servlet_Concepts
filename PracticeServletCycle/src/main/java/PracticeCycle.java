import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class PracticeCycle extends GenericServlet {
    @Override
    public void init() throws ServletException {
        System.out.println("inti method call");
    }

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        System.out.println("Service Method call--- res");
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2> Jai Sita Mata </h2>");
    }

    @Override
    public void destroy() {
        System.out.println("destroy method call");
    }
}
