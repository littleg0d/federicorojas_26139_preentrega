package com.proyecto.articulo;

import com.proyecto.articulo.model.Categoria;
import com.proyecto.articulo.model.repository.Repositorio;
import java.util.Scanner;
import static com.proyecto.articulo.utils.Genericos.eliminarAmbiguo;
import static com.proyecto.articulo.utils.Genericos.consultarAmbiguo;
import static com.proyecto.articulo.utils.Lector.leerTextoNoVacio;
import static com.proyecto.articulo.utils.Lector.leerEntero;

public class MenuCategorias {

    public static void menuCategorias(Scanner sc,Repositorio<Categoria> categorias){
        int op;
        do{
            System.out.println("1 - Cargar Categoria ");
            System.out.println("2 - Listar Categorias");
            System.out.println("3 - Consultar Categorias");
            System.out.println("4 - Modificar una Categoria ");
            System.out.println("5 - Eliminar Categoria ");
            op=leerEntero(sc, "Ingrese una opcion, 0 para volver atras ");
            switch(op){
                case 1: {
                    cargarCategoria(sc,categorias);
                    break;
                }
                case 2: {
                    categorias.listar();
                    break;
                }
                case 3: {
                    System.out.println("---- CONSULTAR CATEGORIA ----");
                    consultarAmbiguo(sc,categorias,"Categoria");
                    break;
                }
                case 4:{
                    modificarCategoria(sc,categorias);
                    break;
                }
                case 5: {
                    System.out.println("---- ELIMINAR CATEGORIA ----");
                    eliminarAmbiguo(sc,categorias,"Categoria");
                    break;
                }
                case 0: break;
                default: {
                    System.out.println("No escogio ninguna de las opciones");
                }
            }
        }
        while(op != 0);
    }
    public static void cargarCategoria(Scanner sc, Repositorio<Categoria> categorias){
        int cod;
        String nombre,descripcion;
        categorias.listar();
        System.out.println("--- CARGAR CATEGORIA ---");

        cod = leerEntero(sc, "Ingrese el codigo de la categoria que quiere agregar ");
        nombre=leerTextoNoVacio(sc, "Ingrese el nombre de la categoria");
        descripcion=leerTextoNoVacio(sc,"Ingrese el nombre de la categoria ");
        Categoria categoria = new Categoria(cod,nombre,descripcion);
        if(!categorias.agregar(categoria)) {
            System.out.println("Categoria ya existe");
            return;
        }
        System.out.println("Categoria agregado");
    }
    public static void modificarCategoria(Scanner sc, Repositorio<Categoria> categorias){
        System.out.println("---- MODIFICAR CATEGORIA ----");
        int cod = leerEntero(sc, "Ingrese el codigo de la categoria a actualizar");
        Categoria e;
        if((e=categorias.buscar(cod))==null)
        {
            System.out.println("Categoria no existe");
            return;
        }
        String nombre = leerTextoNoVacio(sc, "Ingrese el nombre de la categoria");
        String descripcion= leerTextoNoVacio(sc,"Ingrese la descripcion de la categoria ");

        e.setNombre(nombre);
        e.setDescripcion(descripcion);
        System.out.println("Categoria modificada");
    }
}
