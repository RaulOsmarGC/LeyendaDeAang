package com.clase;

public class Katara extends MaestroUnElemento implements IMaestroAgua{

    public Katara(String nombre, String nacion) {
        super(nombre, nacion);
    }

    @Override
    public void controlarAgua() {
        System.out.println("Katara crea un látigo de agua.");
    }

    @Override
    void atacar() {
        System.out.println("Katara ataca con su látigo para atacar.");
    }
}
