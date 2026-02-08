
package main.java.org.example;

import main.java.org.example.entidadess.Marca;
import main.java.org.example.entidadess.Producto;



public class Main {
    public static void main(String[] args) {



        System.out.println("Hello and welcome!");


        Producto producto = new Producto();
        producto.setNombre("coso00000000000000nanna000");
        System.out.println(producto.getNombre());

        System.out.println(producto.getNombre());
        producto.setNombre("no");
        System.out.println(producto.getNombre());
        producto.setNombre("tiamo");
        System.out.println(producto.getNombre());
        Producto producto2 = new Producto("amarillo");
        System.out.println(producto2.getNombre());
        producto.setNombre("tiamo");
        System.out.println(producto2.getNombre());

        Marca marca = new Marca();
        marca.setNombre("Matiii");
        System.out.println(marca.getNombre());
        marca.setColor("gentille");
        System.out.println(marca.getColor());
    }
}



