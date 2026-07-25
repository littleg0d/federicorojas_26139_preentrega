package com.proyecto.articulo.model;

public class ArticuloAlimenticio extends Articulo {

    private int vencimientoDias;

    public ArticuloAlimenticio(int codigo, double precio, String nombre, Categoria categoria, int dias) {
        super(codigo, precio, nombre, categoria);
        this.vencimientoDias = dias;
    }

    @Override
    public String getTipoArticulo() {
        return "Alimenticio";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Días para vencimiento: " + this.vencimientoDias;
    }

    @Override
    public double calcularPrecio() {
        if(this.vencimientoDias >=3)
            return (getPrecio()*0.5);
        else
            return (getPrecio()*0.9);
    }

    public int getVencimientoDias() {
        return vencimientoDias;
    }

    public void setVencimientoDias(int vencimientoDias) {
        this.vencimientoDias = vencimientoDias;
    }


}
