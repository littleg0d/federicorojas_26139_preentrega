package com.proyecto.articulo.utils;

import com.proyecto.articulo.model.interfaces.Identificable;
import com.proyecto.articulo.model.repository.Repositorio;

import java.util.Scanner;

public class Genericos {
    public static <T extends Identificable> void eliminarAmbiguo(Scanner sc, Repositorio<T> repo, String tipo){
        int cod = Lector.leerEntero(sc, "Ingrese el codigo del elemento a eliminar");
        T elemento = repo.buscar(cod);
        if (elemento == null) {
            System.out.println(tipo+"  no existe");
            return;
        }
        if(!repo.borrar(elemento))
        {
            System.out.println(tipo+" no existe");
            return;
        }
        System.out.println(tipo+" eliminado");
    }

    public static <T extends Identificable> void consultarAmbiguo(Scanner sc, Repositorio<T> repo, String tipo){
        int cod = Lector.leerEntero(sc, "Ingrese el codigo que quiere consultar");
        T e = repo.buscar(cod);
        if (e == null) {
            System.out.println(tipo+" no existe");
            return;
        }
        System.out.println(e);
    }
}
