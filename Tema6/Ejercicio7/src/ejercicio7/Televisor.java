/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio7;

/**
 *
 * @author ruskakimadze
 */
public class Televisor implements ControlRemoto {
    //atributos
    private boolean encendidio; //no aniademos getset
    private int canal;
    private int volumen;
    
    //constructores
    public Televisor() {
        this.encendidio = false;
        this.canal = 1;
        this.volumen = 10;
    }
    
    public Televisor(boolean encendidio, int canal, int volumen) {
        this.encendidio = encendidio;
        this.canal = canal;
        this.volumen = volumen;
    }
    //metodos
    //getters y setters

    public void setCanal(int canal) {
        this.canal = canal;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }
    
    public int getCanal() {
        return canal;
    }

    public int getVolumen() {
        return volumen;
    }

    @Override
    public void apagar() {
        if(this.encendidio){
            System.out.println("La TV se apagará en 10s");
            this.encendidio = false;
        } 
    }

    @Override
    public void encender() {
          
        if(!this.encendidio){
            this.encendidio = true;
            System.out.println("El canal actual es: "  + this.canal);
        }
    }

    @Override
    public void bajarVolumen() {
        if(this.encendidio){
            
            this.volumen --;
            System.out.println("El volumen actual es: " + this.volumen);
        }    
    }

    @Override
    public void subirVolumen() {
        if(this.encendidio){
            this.volumen ++;
            System.out.println("El volumen actual es: " + this.volumen);
        }     
    
    }

    //los metodos de interface
    @Override
    public void cambiarCanal(float canal) {
        if(this.encendidio){
            this.canal = (int)canal;
            System.out.println("El canal actual es: " + this.canal);
        } 
    }

    //toString
    @Override
    public String toString() {
        return "Encendido es: " + this.encendidio +
                "\ncanal es: " + this.canal + 
                "\nvolumen es: " + this.volumen;
    }

    

    
}
