package com.clase;

public class Zuko extends MaestroUnElemento implements IMaestroFuego{

    public Zuko(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void controlarFuego() {
        System.out.println("Zuko crea una pared de fuego.");
    }

    @Override
    public void atacar(){
        System.out.println("Zuko lanza una patada ígnea.");
    }
}
