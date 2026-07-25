package com.proyecto.articulo.model.repository;

import com.proyecto.articulo.model.interfaces.Identificable;

import java.util.ArrayList;

public class Repositorio <T extends Identificable>{

    private ArrayList<T> baseDeDatos = new ArrayList<>();
    public boolean agregar(T objeto)
    {
        if(buscar(objeto.getCodigo() ) != null  ){
            return false;
        }
        baseDeDatos.add(objeto);
        return true;

    }



    public void consultar(int codigo){
        if(buscar(codigo) != null){
            System.out.println(baseDeDatos.get(codigo));
        }
    }
    public boolean borrar(T objeto)
    {
        if(buscar(objeto.getCodigo()) != null){
            baseDeDatos.remove(objeto);
            return true;
        }
        return false;
    }
    public boolean estaVacio(){
        return baseDeDatos.isEmpty();
    }
    public void listar(){
        if (baseDeDatos.isEmpty()) {
            System.out.println("Lista vacia");
            return;
        }

        for(T objeto : baseDeDatos){
            System.out.println(objeto);
        }
        return;
    }

    public T buscar(int codigo)
    {
        for (T objeto : baseDeDatos){
            if (objeto.getCodigo() == codigo)
                return objeto;
        }
        return null;
    }
}
