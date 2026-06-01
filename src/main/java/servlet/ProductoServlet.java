package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/producto")
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h1>Servlet funcionando correctamente</h1>");
        out.println("<h2>Metodo GET ejecutado</h2>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h1>Metodo POST ejecutado</h1>");
        out.println("<p>Nombre recibido: " + nombre + "</p>");
    }
}