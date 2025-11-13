package models;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Esta clase representa un item en el carrito de compras.
 * Contiene la cantidad del producto y una referencia al producto asociado.
 * Además, incluye un método para calcular el subtotal
 */

import java.util.Objects;

public class ItemCarro {
    private int cantidad;
    private Producto producto;

    /* Constructor */
    public ItemCarro(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.producto = producto;
    }

    /* Métodos getters y setters */
    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    /* Método para comparar si un item ya está en el carrito */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemCarro itemCarro = (ItemCarro) o;
        return Objects.equals(producto.getId(), itemCarro.producto.getId())
                && Objects.equals(cantidad, itemCarro.cantidad);
    }

    /* Método para obtener el subtotal del item */
    public double getSubtotal() {
        return cantidad * producto.getPrecio();
    }
}
