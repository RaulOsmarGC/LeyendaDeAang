package com.clase;

public abstract class MaestroUnElemento extends Personaje {

    public MaestroUnElemento(String nombre, String nacion) {
        super(nombre, nacion);
    }
    abstract void atacar();

}
