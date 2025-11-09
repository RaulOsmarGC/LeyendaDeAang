package com.clase;

public class Personaje {
    protected String nombre;
    protected String nacion;

    public Personaje(String nombre, String nacion){
        this.nombre = nombre;
        this.nacion = nacion;
    }

    public void presentarse(){
        System.out.println("Hola, mi nombre es " + nombre + " de la nación " + nacion + ".");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacion() {
        return nacion;
    }

    public void setNacion(String nacion) {
        this.nacion = nacion;
    }
}
