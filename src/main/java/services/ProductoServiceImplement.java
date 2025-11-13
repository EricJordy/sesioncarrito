package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Esta es la página principal que muestra opciones para
 * acceder a otras secciones del sistema, como los productos y el login
 * También incluye un enlace de "Cerrar sesión" y un botón para volver al inicio
 */

import models.Producto;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService {
    @Override
    public List<Producto> listar() {
        /* Aquí estamos retornando una lista de productos predefinidos.
           Esto simula una base de datos para la demostración del sistema.
           Cada producto tiene un id, nombre, tipo y precio. */
        return Arrays.asList(
                new Producto(1L, "Computador", "Tecnología", 900),
                new Producto(2L, "Mouse", "Tecnología", 15),
                new Producto(3L, "Cocina", "Cocina", 80),
                new Producto(4L, "Monitor", "Tecnología", 160),
                new Producto(5L, "Sofá", "Muebles", 150)
        );
    }

    @Override
    public Optional<Producto> porId(Long id) {
        /* Convertimos la lista de productos en un Stream, luego filtramos
           por el ID recibido como parámetro para obtener un producto específico.
           Si encontramos un producto con el ID, lo devolvemos, de lo contrario, retornamos Optional.empty() */
        return listar().stream()
                .filter(p -> p.getId().equals(id))  // Filtramos por el ID
                .findAny();  // Retorna el primer producto que coincida
    }
}
