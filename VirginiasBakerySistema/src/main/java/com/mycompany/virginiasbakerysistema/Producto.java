package com.mycompany.virginiasbakerysistema;

// Clase padre para aplicar polimorfismo
public class Producto {

    protected int codigo;
    protected String nombre;
    protected double precio;

    // Constructor
    public Producto(int codigo, String nombre, double precio) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Metodo que sera sobrescrito por las clases hijas
    public String mostrarInformacion() {

        return "Codigo: " + codigo
                + "\nNombre: " + nombre
                + "\nPrecio: ₡" + precio;
    }

    // Getters
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
}