
package main.java.org.example.entidadess;

public class Producto {
    private String nombre;

//costructor vacio

    public Producto() { }

//constructor
    public Producto(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
