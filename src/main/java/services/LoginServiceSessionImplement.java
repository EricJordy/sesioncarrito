package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Esta clase implementa la interfaz LoginService
 * Su función es verificar si el usuario ha iniciado sesión
 */

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

public class LoginServiceSessionImplement implements LoginService {
    @Override
    public Optional<String> getUsername(HttpServletRequest request) {
        /* Obtenemos la sesión HTTP actual */
        HttpSession session = request.getSession();

        /* Recuperamos el atributo 'username' almacenado en la sesión */
        String username = (String) session.getAttribute("username");

        /* Si existe un 'username' en la sesión, lo devolvemos, sino, retornamos Optional.empty() */
        if (username != null) {
            return Optional.of(username);
        }
        return Optional.empty();
    }
}
