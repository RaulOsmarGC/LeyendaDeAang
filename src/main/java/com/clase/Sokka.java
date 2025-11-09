package com.clase;

public class Sokka extends Personaje implements IEstratega{

    public Sokka(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void planearBatalla(){
        System.out.println("Sokka planea el siguiente movimiento del equipo Avatar.");
    }
}
