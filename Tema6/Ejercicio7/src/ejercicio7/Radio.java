/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio7;

/**
 *
 * @author ruskakimadze
 */
public class Radio implements ControlRemoto{
    //atributos
    private boolean encencido;
    private float emisora;
    private int volumen;
    
    //constructores
    public Radio() {
        this.encencido = false;
        this.emisora = 80.0f;
        this.volumen = 15;
    }
    
    public Radio(boolean encencido, float emisora, int volumen) {
        this.encencido = encencido;
        this.emisora = emisora;
        this.volumen = volumen;
    }
    
    
    //metodos
    //getters y setters
    public void setEmisora(float emisora) {
        this.emisora = emisora;
    }
    
    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }
    
    public float getEmisora() {
        return emisora;
    }

    public int getVolumen() {
        return volumen;
    }

    @Override
    public void apagar() {
        if(this.encencido){
            this.encencido = false;
            System.out.println("El radio se apagará en 5 minutos");
        }
    }

    @Override
    public void encender() {
        if(!this.encencido){
            this.encencido = true;
            System.out.println("El radio ha encedidio");
        }    
    }

    @Override
    public void bajarVolumen() {
        if(this.encencido){
            this.volumen -= 5;
            System.out.println("El volumen actual es: " + this.volumen);
        }
    }
    

    @Override
    public void subirVolumen() {
        if(this.encencido){
            this.volumen += 5;
            System.out.println("El volumen actual es: " + this.volumen);
        }
    }

    @Override
    public void cambiarCanal(float emisora) {
        if(this.encencido){
            this.emisora = emisora;
            System.out.println("La emisora actual de la radio es: " + this.emisora);
        }    
    }
    
    
    
    
    //los metodos 
    //toString
    @Override
    public String toString() {
        return "Encendido es: " + this.encencido + 
                "\nLa emisora es: " + this.emisora + 
                "\nEl volumen es: " + this.volumen;
    }
    
    
}
