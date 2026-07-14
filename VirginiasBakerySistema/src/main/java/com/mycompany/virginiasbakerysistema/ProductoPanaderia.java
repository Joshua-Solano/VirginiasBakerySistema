package com.mycompany.virginiasbakerysistema;

// Producto de panaderia hereda de Producto
public class ProductoPanaderia extends Producto {

    private String categoria;

    // Constructor
    public ProductoPanaderia(
            int codigo,
            String nombre,
            double precio,
            String categoria) {

        super(codigo, nombre, precio);

        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    // Polimorfismo
    @Override
    public String mostrarInformacion() {

        return "PRODUCTO DE PANADERIA"
                + "\nCodigo: " + codigo
                + "\nNombre: " + nombre
                + "\nPrecio: ₡" + precio
                + "\nCategoria: " + categoria;
    }
}