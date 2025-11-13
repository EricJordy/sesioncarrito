package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Es una interfaz que define los métodos para gestionar la sesión de usuario
 */

import jakarta.servlet.http.HttpServletRequest;
import java.util.Optional;

public interface LoginService {
    /* Método para obtener el nombre de usuario de la sesión HTTP */
    Optional<String> getUsername(HttpServletRequest request);
}
