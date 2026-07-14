package com.mycompany.virginiasbakerysistema;

// Cliente hereda de Persona
public class Cliente extends Persona {

    private String telefono;

    // Constructor
    public Cliente(String nombre, String telefono) {
        super(nombre);
        this.telefono = telefono;
    }

    // Getter
    public String getTelefono() {
        return telefono;
    }

    // Setter
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Polimorfismo mediante sobrescritura
    @Override
    public String toString() {

        return "Nombre: " + nombre +
               "\nTelefono: " + telefono;
    }
}