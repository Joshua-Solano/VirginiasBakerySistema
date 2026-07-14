package com.mycompany.virginiasbakerysistema;

import java.util.ArrayList;

public class GestorProductos {

    // Coleccion principal del sistema
    private ArrayList<Producto> productos;

    // Constructor
    public GestorProductos() {
        productos = new ArrayList<>();
    }

    // Agregar producto
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    // Obtener lista
    public ArrayList<Producto> getProductos() {
        return productos;
    }
}