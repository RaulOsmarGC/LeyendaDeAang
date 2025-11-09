package com.clase;

public class Iroh extends MaestroUnElemento implements IMaestroFuego, ISabio {

    public Iroh(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void controlarFuego() {
        System.out.println("Iroh crea una pared de fuego.");
    }

    @Override
    void atacar() {
        System.out.println("Iroh expulsa su aliento de fuego.");
    }

    @Override
    public void darConsejoFilosofico(){
        System.out.println("El orgullo no es lo opuesto de la vergüenza sino su fuente; la humildad pura es el único antídoto para la vergüenza.\n");
    }

}
