package controllers;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Es un Servlet que se encarga de gestionar la
 * visualización de los productos en una página web.
 * Recupera la lista de productos y la muestra en una tabla HTML
 * Si el usuario ha iniciado sesión, se incluye información adicional
 * como el precio y la opción de agregar productos al carrito
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import services.LoginService;
import services.LoginServiceSessionImplement;
import services.ProductoService;
import services.ProductoServiceImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;
@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /*para obtener la lista de productos */
        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        /* autenticación para verificar si el usuario ha iniciado sesión */
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset=\"UTF-8\">");
            out.println("<title>Listado de Productos</title>");
            out.println("<link rel=\"stylesheet\" href=\"" + req.getContextPath() + "/css/estilos.css\">");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Listado de Productos!</h1>");
            if (usernameOptional.isPresent()) {
                out.println("<div style='color: blue;'>Hola " + usernameOptional.get() + " Bienvenido!</div>");
            }

            /* Imprimimos la lista de productos en una tabla */
            out.println("<table>");
            out.println("<tr>");
            out.println("<th>id</th>");
            out.println("<th>nombre</th>");
            out.println("<th>tipo</th>");
            if (usernameOptional.isPresent()) {
                out.println("<th>precio</th>");
                out.println("<th>Opciones</th>");
            }
            out.println("</tr>");
            productos.forEach(p -> {
                out.println("<tr>");
                out.println("<td>" + p.getId() + "</td>");
                out.println("<td>" + p.getNombre() + "</td>");
                out.println("<td>" + p.getTipo() + "</td>");
                if (usernameOptional.isPresent()) {
                    out.println("<td>" + p.getPrecio() + "</td>");
                    out.println("<td><a href=\"" + req.getContextPath() + "/agregar-carro?id=" + p.getId() + "\">Agregar Producto al carrito</a></td>");
                }
                out.println("</tr>");
            });
            out.println("</table>");

            /* Botón para volver al inicio */
            out.println("<div class=\"volver-container\"><a href=\"" + req.getContextPath() + "/index.html\" class=\"btn btn-volver\">Volver al inicio</a></div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}

