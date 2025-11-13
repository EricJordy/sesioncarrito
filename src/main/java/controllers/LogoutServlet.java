package controllers;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Esta clase maneja la acción de cerrar sesión
 * redirige al usuario a la página de login para que pueda volver a autenticarse
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import services.LoginService;
import services.LoginServiceSessionImplement;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        /* Servicio de autenticación para verificar si el usuario está logueado */
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> username = auth.getUsername(req);

        /* Si el usuario está logueado, invalidamos su sesión */
        if (username.isPresent()) {
            HttpSession session = req.getSession();
            session.invalidate();
        }

        /* Redirigimos al usuario a la página de login */
        resp.sendRedirect(req.getContextPath() + "/login.html");
    }
}
