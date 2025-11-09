package com.clase;

public class Toph extends MaestroUnElemento implements IMaestroTierra{

    public Toph(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void controlarTierra() {
        System.out.println("Toph crea un pilar de roca.");
    }

    @Override
    public void atacar(){
        System.out.println("Toph usa Tierra Control para atacar.");
    }

}
