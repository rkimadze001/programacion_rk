/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio5;

/**
 *
 * @author ruskakimadze
 */
public class Ornitorrinco extends Mamifero implements Oviparo{
    //atributos
    private int numeroDeHuevos;
    
    //constructores
    public Ornitorrinco() {
        super();
        this.numeroDeHuevos = 0;
    }

    public Ornitorrinco(int numeroDeHuevos, String nombre, String sexo, String color, int edad) {
        super(nombre, sexo, color, edad);
        this.numeroDeHuevos = numeroDeHuevos;
    }
    
    //metodos
    //getters y setters

    public void setNumeroDeHuevos(int numeroDeHuevos) {
        this.numeroDeHuevos = numeroDeHuevos;
    }
    
    public int getNumeroDeHuevos() {
        return numeroDeHuevos;
    }
    
    //los metodos de interface
    @Override
    public void obtenerMensajeOviparo(){
        System.out.println("El ornitorrinco es un mamífero ovíparo");
    }
    
    @Override
    public void ponerHuevo(){
        this.numeroDeHuevos ++;
    }
    
    @Override
    public void incubarHuevo(){
        this.numeroDeHuevos --;
    }
    
    
    @Override
    public void mostrarNumHuevos(){
        System.out.println("El numero do huegos del ornitottico " + super.getNombre() + " es: " + this.numeroDeHuevos);
    }
    
    
    //toString

    @Override
    public String toString() {
        return super.toString()+  " y el numero de huevos es " + this.numeroDeHuevos;
    }

   
   
}
