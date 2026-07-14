package com.mycompany.virginiasbakerysistema;

// Producto bebida hereda de Producto
public class ProductoBebida extends Producto {

    private double mililitros;

    // Constructor
    public ProductoBebida(
            int codigo,
            String nombre,
            double precio,
            double mililitros) {

        super(codigo, nombre, precio);

        this.mililitros = mililitros;
    }

    public double getMililitros() {
        return mililitros;
    }

    // Polimorfismo
    @Override
    public String mostrarInformacion() {

        return "BEBIDA"
                + "\nCodigo: " + codigo
                + "\nNombre: " + nombre
                + "\nPrecio: ₡" + precio
                + "\nCantidad: "
                + mililitros
                + " ml";
    }
}