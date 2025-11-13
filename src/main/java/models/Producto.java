package models;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 12/11/2025  Versión: 1.0
 * Descripción: Esta clase representa a un producto dentro del sistema.
 * Tiene atributos como id, nombre, tipo y precio, los cuales definen las características
 * de cada producto. Además, incluye los métodos getters y setters para acceder a loos atributos
 */

public class Producto {
    private Long id;
    private String nombre;
    private String tipo;
    private int precio;

    /* Constructor vacío */
    public Producto() {
    }

    /* Constructor con todos los parámetros */
    public Producto(Long id, String nombre, String tipo, int precio) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
    }

    /* Métodos getters y setters */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }
}
