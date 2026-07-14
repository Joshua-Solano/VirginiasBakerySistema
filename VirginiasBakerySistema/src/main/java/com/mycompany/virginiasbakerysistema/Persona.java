package com.mycompany.virginiasbakerysistema;

// Clase padre para aplicar herencia
public class Persona {

    // Atributo protegido para que las clases hijas puedan acceder
    protected String nombre;

    // Constructor
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    // Getter
    public String getNombre() {
        return nombre;
    }

    // Setter
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
