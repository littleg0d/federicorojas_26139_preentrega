package com.proyecto.articulo.utils;

import java.util.Scanner;

public class Lector {
    public static int leerEntero(Scanner sc, String msg){

        while (true){
            try{
                System.out.println(msg);
                return Integer.parseInt(sc.nextLine());
            }
            catch(NumberFormatException e) {
                System.out.println(" Error: ingrese un numero valido ");
            }
        }}

    public static double leerDoubleNoNegativo(Scanner sc, String msg) {

        while (true) {
            try {
                System.out.print(msg+"\n");
                double valor = Double.parseDouble(sc.nextLine());

                if (valor < 0) {
                    System.out.println("Error: el precio no puede ser negativo.");
                    continue;
                }

                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número decimal válido.");
            }
        }
    }

    public static String leerTextoNoVacio(Scanner sc, String msg){
        while (true){
            System.out.println(msg);
            String texto = sc.nextLine();
            if (!texto.trim().isEmpty())
                return texto.trim();
            System.out.println(" Error: ingrese un texto valido ");
        }
    }
}
