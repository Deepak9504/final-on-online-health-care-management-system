
package controller;
import dao.AppointmentDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class AppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest r,HttpServletResponse s)
            throws IOException {
        AppointmentDAO.book(
                r.getParameter("email"),
                r.getParameter("doctor"),
                r.getParameter("date")
        );
        s.sendRedirect("dashboard.jsp");
    }
}
