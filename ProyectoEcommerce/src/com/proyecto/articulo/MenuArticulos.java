package com.proyecto.articulo;

import com.proyecto.articulo.model.Articulo;
import com.proyecto.articulo.model.ArticuloAlimenticio;
import com.proyecto.articulo.model.ArticuloElectronico;
import com.proyecto.articulo.model.Categoria;
import com.proyecto.articulo.model.repository.Repositorio;
import com.proyecto.articulo.utils.Lector;

import java.util.Scanner;


import static com.proyecto.articulo.utils.Genericos.*;

public class MenuArticulos {
    public static void menuArticulos(Scanner sc, Repositorio<Articulo> articulos, Repositorio<Categoria> categorias){
        int op;
        do{
            System.out.println("1 - Ingresar Articulo ");
            System.out.println("2 - Listar Articulos");
            System.out.println("3 - Consultar un articulo");
            System.out.println("4 - Modificar Articulo ");
            System.out.println("5 - Eliminar Articulo ");
            op= Lector.leerEntero(sc, "Ingrese una opcion, 0 para volver atras ");
            switch(op) {
                case 1: {
                    ingresarArticulo(sc, articulos, categorias);
                    break;
                }
                case 2: {
                    articulos.listar();
                    break;
                }
                case 3: {
                    System.out.println("---- CONSULTAR ARTICULO ---- ");
                    consultarAmbiguo(sc, articulos, "Articulo");
                    break;
                }
                case 4: {
                    modificarArticulo(sc, articulos, categorias);
                    break;
                }
                case 5: {
                    System.out.println("---- ELIMINAR ARTICULO ----");
                    eliminarAmbiguo(sc, articulos, "Articulo");
                    break;
                }
                case 0:
                    break;

                default: {
                    System.out.println("No escogio ninguna de las opciones");
                }
            }

        }
        while (op!=0);
    }
    public static Categoria pedirCategoriaExistente(Scanner scanner, Repositorio<Categoria> categorias) {
        while (true) {
            int codigoCategoria = Lector.leerEntero(scanner, "Ingrese el código de la categoría: ");

            Categoria categoria = categorias.buscar( codigoCategoria);

            if (categoria != null) {
                return categoria;
            }

            System.out.println("Error: la categoría no existe.");
        }
    }
    public static void ingresarArticulo(Scanner sc, Repositorio<Articulo> articulos,  Repositorio<Categoria> categorias){
        System.out.println("\n --- INGRESAR  ARTICULO ---");
        if (categorias.estaVacio()){
            System.out.println("No hay categorias cargadas para crear el articulo ");
            return;
        }
        System.out.println("1 - Articulo electronico ");
        System.out.println("2 - Articulo alimenticio ");
        int tipo;
        do {
            tipo= Lector.leerEntero(sc,"Ingrese el tipo de articulo para cargar ");
            if(tipo!=1 && tipo!=2){
                System.out.println("Tipo de articulo no valido ");
            }
        } while (tipo!=1 && tipo!=2);
        int codigo = Lector.leerEntero(sc, "Ingrese el codigo del articulo ");
        if (articulos.buscar(codigo) != null)
        {
            System.out.println("Articulo ya existente");
            return;
        }
        String nombre = Lector.leerTextoNoVacio(sc, "Ingrese el nombre del articulo");
        double precio = Lector.leerDoubleNoNegativo(sc, "Ingrese el precio del articulo");

        categorias.listar();
        Categoria categoria = pedirCategoriaExistente(sc, categorias);

        Articulo articulo;
        if (tipo==1){
            int garantia = Lector.leerEntero(sc,"Ingrese el garantia del articulo electronico ");
            articulo = new ArticuloElectronico(codigo,precio,nombre,categoria,garantia);
        }
        else
        {
            int vencimiento = Lector.leerEntero(sc,"Ingrese el vencimiento del articulo alimenticio  ");
            articulo= new ArticuloAlimenticio(codigo,precio,nombre,categoria,vencimiento);
        }

        if(articulos.agregar(articulo)){
            System.out.println("Articulo agregado");
            System.out.println("Resumen del objeto creado: ");
            System.out.println(articulo);
            return;
        }
        System.out.println("Articulo no se pudo agregar");



    }
    public static void  modificarArticulo(Scanner sc, Repositorio<Articulo> articulos, Repositorio<Categoria> categorias){
        System.out.println("---- MODIFICAR ARTICULO ---- ");
        int cod = Lector.leerEntero(sc, "Ingrese el codigo del articulo a modificar");
        Articulo art = articulos.buscar(cod);
        if (art == null) {
            System.out.println("Articulo no se encontro ");
            return;
        }
        String nuevoNombre = Lector.leerTextoNoVacio(sc, "Ingrese el nombre del articulo a modificar");
        double nuevoPrecio = Lector.leerDoubleNoNegativo(sc,"Ingresa el precio del articulo a modificar");
        categorias.listar();
        Categoria nuevaCategoria = pedirCategoriaExistente(sc, categorias);
        art.setNombre(nuevoNombre);
        art.setPrecio(nuevoPrecio);
        art.setCategoria(nuevaCategoria);
        System.out.println("Articulo modificado");


    }
}
