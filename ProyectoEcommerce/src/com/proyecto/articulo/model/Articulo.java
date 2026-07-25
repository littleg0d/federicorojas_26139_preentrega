package com.proyecto.articulo.model;

import com.proyecto.articulo.model.interfaces.Identificable;
import com.proyecto.articulo.model.interfaces.PrecioFinal;

public abstract class Articulo implements PrecioFinal, Identificable {
    private int codigo;
    private double precio;
    private String nombre;
    private Categoria categoria;

    public Articulo() {
    }

    public Articulo(int codigo, double precio, String nombre, Categoria categoria) {
        this.codigo = codigo;
        this.precio = precio;
        this.nombre = nombre;
        this.categoria = categoria;
    }

    public int getCodigo() {
        return codigo;
    }

    public double getPrecio() {
        return precio;
    }

    public abstract String getDetalleEspecifico();

    public abstract String getTipoArticulo();

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Artículo " +
                "codigo= " + codigo +
                ", nombre= " + nombre  +
                ", precio= " + precio +
                ", categoría= " + categoria.getNombre()  +
                ", tipo= " + this.getTipoArticulo()  +
                ", detalle= " + this.getDetalleEspecifico()  +
                "  precio final: "+calcularPrecio()+' ';
    }
}