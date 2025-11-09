package com.clase;

import java.util.ArrayList;

public class ReunionEquipoAvatar {
    public static void main(String[] args) {
        ArrayList<Personaje> equipoAvatar = new ArrayList<>();
        Aang aang = new Aang("Aang", "Templo Aire");
        Katara katara = new Katara("Katara", "Tribu Agua del Sur");
        Sokka sokka = new Sokka("Sokka", "Tribu Agua del Sur");
        Toph toph = new Toph("Toph Beifong", "Reino Tierra");
        Zuko zuko = new Zuko("Zuko", "Nación del Fuego");
        Iroh iroh = new Iroh("Iroh", "Nación del Fuego");

        equipoAvatar.add(aang);
        equipoAvatar.add(katara);
        equipoAvatar.add(sokka);
        equipoAvatar.add(toph);
        equipoAvatar.add(zuko);
        equipoAvatar.add(iroh);

        System.out.println("Presentación Equipo Avatar:");
        for (Personaje miembro : equipoAvatar) {
            miembro.presentarse();
        }

        for (Personaje miembro : equipoAvatar) {
            if (miembro instanceof IEstratega) {
                IEstratega estratega = (IEstratega) miembro;
                estratega.planearBatalla();
            }

            if (miembro instanceof ISabio) {
                System.out.println("\nConsejo del tío Iroh: ");
                ISabio sabio = (ISabio) miembro;
                sabio.darConsejoFilosofico();
            }

            if (miembro instanceof IMaestroAgua) {
                IMaestroAgua maestro = (IMaestroAgua) miembro;
                maestro.controlarAgua();
            }

            if (miembro instanceof IMaestroTierra) {
                IMaestroTierra maestro = (IMaestroTierra) miembro;
                maestro.controlarTierra();
            }

            if (miembro instanceof IMaestroFuego) {
                IMaestroFuego maestro = (IMaestroFuego) miembro;
                maestro.controlarFuego();
            }

            if (miembro instanceof IMaestroAire) {
                IMaestroAire maestro = (IMaestroAire) miembro;
                maestro.controlarAire();
            }
        }
    }
}

/*
Polimorfismo: ¿Por qué fue posible añadir objetos de tipos tan diferentes (Aang, Sokka, Iroh) a la misma lista
ArrayList<Personaje>?
Debido a que los elementos tienen un "ancestro en común", por eso todos se pueden meter dentro de una misma
lista

instanceof y Casting: En la Parte 2, ¿por qué fue necesario usar instanceof antes de llamar a planearBatalla()?
Para saber el tipo de interfaz que viene incluido en cada personaje del equipo Avatar.

¿Qué error habría ocurrido si intentaras llamar p.planearBatalla() directamente en la variable
p (que es de tipo Personaje)?
Nos habría dado un error de compilación, únicamente se verían los métodos y atributos de personaje,
pero debido a que no tiene el método presente, tendrá un error.

Diseño de Iroh: ¿Qué dos "tipos" (o contratos) combina la clase Iroh?
IMaestroFuego e ISabio, además de heredar MaestroUnElemento.

¿Cómo demuestra esto la flexibilidad de las interfaces sobre la herencia?
Debido a que la herencia es única nos podría traer problemas, pero las interfaces al ser múltiples, nos
permite añadir habilidades o contratos a la clase correspondiente.

Desafío Futuro (Opcional): ¿Cómo modelarías a un Maestro-Lava (como Bolin de "La Leyenda de Korra")?
Un Maestro-Lava es, fundamentalmente, un Maestro Tierra que ha desbloqueado una habilidad especial.
¿Usarías herencia, una interfaz, o ambas? Justifica tu diseño.
Usaría ambas: la herencia que ya existe y una nueva interfaz.
 */