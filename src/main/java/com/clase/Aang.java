package com.clase;

public class Aang extends Personaje implements IMaestroAire, IMaestroFuego, IMaestroAgua, IMaestroTierra{

    public Aang(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void controlarAgua() {
        System.out.println("Aang crea un látigo de agua.");
    }

    @Override
    public void controlarAire() {
        System.out.println("Aang crea una esfera de aire.");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Aang crea una pared de fuego.");
    }

    @Override
    public void controlarTierra() {
        System.out.println("Aang crea un pilar de roca.");
    }
}
