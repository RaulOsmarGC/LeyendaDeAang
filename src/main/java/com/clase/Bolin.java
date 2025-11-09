package com.clase;

public class Bolin extends MaestroUnElemento implements IMaestroTierra, IMaestroLava{

    public Bolin(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void controlarLava() {
        System.out.println("Bolin derrite la tierra y crea un foso de lava.");
    }

    @Override
    public void controlarTierra() {
        System.out.println("Bolin levanta un muro de tierra.");
    }

    @Override
    void atacar() {
        System.out.println("Bolin lanza un disco de roca.");
    }
}
