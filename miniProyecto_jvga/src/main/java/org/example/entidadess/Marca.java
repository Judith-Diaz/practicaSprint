package main.java.org.example.entidadess;

public class Marca{
    private String nombre;
    private String descripcion;
    private String color;

    /*constructor vacio*/
    public Marca() {
    }
    /*constructor*/
    public Marca(String descripcion, String color, String nombre) {
        this.descripcion = descripcion;
        this.color = color;
        this.nombre = nombre;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

}
