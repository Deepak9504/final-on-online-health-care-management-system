package controller;
import dao.UserDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest r,HttpServletResponse s)
            throws IOException {
        if(UserDAO.login(
                r.getParameter("email"),
                r.getParameter("password")
        )) s.sendRedirect("dashboard.jsp");
        else s.sendRedirect("login.jsp?error=invalid");
    }
}
