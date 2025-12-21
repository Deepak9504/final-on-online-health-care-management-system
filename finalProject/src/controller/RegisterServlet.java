package controller;
import dao.UserDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest r,HttpServletResponse s)
            throws IOException {
        if(UserDAO.register(
                r.getParameter("name"),
                r.getParameter("email"),
                r.getParameter("password"),
                r.getParameter("role")
        )) s.sendRedirect("login.jsp");
        else s.sendRedirect("error.jsp");
    }
}
