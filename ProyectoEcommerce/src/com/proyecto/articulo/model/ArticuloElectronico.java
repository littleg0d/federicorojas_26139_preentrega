package com.proyecto.articulo.model;

public class ArticuloElectronico extends Articulo {
    private int garantia;
    public ArticuloElectronico(int codigo, double precio, String nombre, Categoria categoria, int garantia) {
        super(codigo, precio, nombre, categoria);
        this.garantia=garantia;
    }
    public int getGarantia() {
        return garantia;
    }
    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }
    @Override
    public String getTipoArticulo() {
        return "Electrónico";
    }
    @Override
    public String getDetalleEspecifico() {
        return "Garantia: " + this.garantia + " meses, ";
    }
    @Override
    public double calcularPrecio() {
        if(this.garantia >- 12)
            return (getPrecio()*1.3);
        else
            return (getPrecio()*0.9);
    }

}
