package com.proyecto.articulo;

import java.util.Scanner;
import com.proyecto.articulo.model.Articulo;
import com.proyecto.articulo.model.Categoria;
import com.proyecto.articulo.model.repository.Repositorio;
import com.proyecto.articulo.utils.Lector;

import static com.proyecto.articulo.MenuArticulos.menuArticulos;
import static com.proyecto.articulo.MenuCategorias.menuCategorias;

public class App {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Repositorio<Articulo> articulos = new Repositorio<>();
        Repositorio<Categoria> categorias = new Repositorio<>();
        int opcion;
        do {
            System.out.println(" \n/////////////////////////////////////////");
            System.out.println("       MENU PRINCIPAL        " );
            System.out.println("///////////////////////////////////////");
            System.out.println("1 - Gestion de Articulos");
            System.out.println("2 - Gestion de Categorias");
            System.out.println("0 - Salir");
            System.out.println("///////////////////////////////////////");
            opcion = Lector.leerEntero(sc, "Ingrese una opcion, 0 para finalizar ");
            switch (opcion) {
                case 1:{
                    menuArticulos(sc,articulos,categorias);
                    break;
                }
                case 2: {
                    menuCategorias(sc,categorias);
                    break;
                }
                case 0: break;
                default:{
                    System.out.println("No ha seleccionado ninguna de las opciones posibles");
                }
            }
        }
            while (opcion != 0);

    }




/*public static void consultarArticulo(Scanner sc, Repositorio<Articulo> articulos){

       int cod = leerEntero(sc, "Ingrese el codigo del articulo a consultar");
       articulos.consultar(cod);
   }*/
/*  public static void eliminarCategoria(Scanner sc, Repositorio<Categoria> categorias){

        int cod = leerEntero(sc, "Ingrese el codigo de la categoria a eliminar");
        if(!categorias.borrar(categorias.buscar(cod)))
            {
                System.out.println("Categoria no existe");
                return;
            }
        System.out.println("Categoria eliminada");
    } */
/* public static void eliminarArticulo(Scanner sc, Repositorio<Articulo> articulos) {
     System.out.println("\n --- ELIMINAR ARTICULO ---");
     int cod = leerEntero(sc, "Ingrese el codigo del articulo a eliminar");
     Articulo art = articulos.buscar(cod);
     if (!articulos.borrar(art)) {
         System.out.println("Articulo no se encontro ");
         return;
     }
     System.out.println("Articulo eliminado");
 }
 /*  public static void consultarCategoria(Scanner sc, Repositorio<Categoria> categorias){
     System.out.println("---- CONSULTAR CATEGORIA ----");
     int cod = leerEntero(sc, "Ingrese el codigo de la categoria a consultar");
     Categoria categoria = categorias.buscar(cod);
     if (categoria == null) {
         System.out.println("Categoria no existe");
     }
     System.out.println(categoria);

 }*/






}