/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio5;

/**
 *
 * @author ruskakimadze
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //crear objetos de cada subclase
        Ornitorrinco ornitorrinco1 = new Ornitorrinco(10,"Omi", "M", "amarillo", 2);
        Murcielago murcielago1 = new Murcielago(100, "Murci", "H", "Gris", 1);
        
        System.out.println("---------- Ornitorrinco 1 ----------");
        System.out.println(ornitorrinco1.toString());
        ornitorrinco1.obtenerMensajeOviparo();
        ornitorrinco1.ponerHuevo();
        ornitorrinco1.incubarHuevo();
        ornitorrinco1.mostrarNumHuevos();
        
        
        System.out.println("\n---------- Murcielago 1 ----------");
        System.out.println(murcielago1.toString());
        murcielago1.obtenerMensajeVolador();
        murcielago1.aumentarAlturaVuelo();
        murcielago1.bajarAlturaVuelo();
        murcielago1.mostrarAlturaVuelo();
        
        //polimorfismo de interfaces
        Oviparo oviparo1;
        System.out.println("\n---------- Ornitorrinco 2 ----------");
        oviparo1 = new Ornitorrinco(5,"Orri", "H", "verde", 1);
        System.out.println(oviparo1.toString());
        oviparo1.obtenerMensajeOviparo();
        oviparo1.ponerHuevo();
        oviparo1.incubarHuevo();
        oviparo1.mostrarNumHuevos();
        
        Volador volador1;
        System.out.println("\n---------- Murcielago 2 ----------");
        volador1 = new Murcielago(100, "Cielo", "M", "Negro", 2);
        System.out.println(volador1.toString());
        volador1.obtenerMensajeVolador();
        volador1.aumentarAlturaVuelo();
        volador1.bajarAlturaVuelo();
        volador1.mostrarAlturaVuelo();
    }
    
}
