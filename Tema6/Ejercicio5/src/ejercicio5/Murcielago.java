/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio5;

/**
 *
 * @author ruskakimadze
 */
public class Murcielago extends Mamifero implements Volador{
    //atributos
    private double alturaDeVuelo;
    //constructores
    public Murcielago() {
        super();
        this.alturaDeVuelo = 0;
    }

    public Murcielago(double alturaDeVuelo, String nombre, String sexo, String color, int edad) {
        super(nombre, sexo, color, edad);
        this.alturaDeVuelo = alturaDeVuelo;
    }
    //metodos
    //getters y setters

    public void setAlturaDeVuelo(double alturaDeVuelo) {
        this.alturaDeVuelo = alturaDeVuelo;
    }
    
    public double getAlturaDeVuelo() {
        return alturaDeVuelo;
    }
    
    //los metodos de interface

    @Override
    public void obtenerMensajeVolador() {
        System.out.println("El murciélagoes un animal volador");
    }

    @Override
    public void aumentarAlturaVuelo() {
        this.alturaDeVuelo += 5;
    }

    @Override
    public void bajarAlturaVuelo() {
        this.alturaDeVuelo -=  5;
        
    }

    @Override
    public void mostrarAlturaVuelo() {
        System.out.println("El murciélago " + super.getNombre() + " esta volando en el altura: " + this.alturaDeVuelo) ;
    }
    
    
    //toString
    @Override
    public String toString() {
        return super.toString()+  " y la altura de vuelo es " + this.alturaDeVuelo;
    }

    
}
