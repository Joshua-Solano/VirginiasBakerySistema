package com.mycompany.virginiasbakerysistema;

// Usuario hereda de Persona
public class Usuario extends Persona {

    private String contrasena;

    // Constructor
    public Usuario(String nombre, String contrasena) {
        super(nombre);
        this.contrasena = contrasena;
    }

    // Getter
    public String getContrasena() {
        return contrasena;
    }

    // Setter
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
