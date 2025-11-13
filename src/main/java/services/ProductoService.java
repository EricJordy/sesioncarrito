package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Esta es una interfaz que define los métodos para trabajar
 * con los productos. Se utiliza en ProductoServiceImplement para asegurar
 * que se implemente la funcionalidad necesaria para listar productos y buscar un producto por su ID
 */

import models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    /* Método que retorna una lista de productos */
    List<Producto> listar();

    /* Método que retorna un producto por su ID */
    Optional<Producto> porId(Long id);
}
