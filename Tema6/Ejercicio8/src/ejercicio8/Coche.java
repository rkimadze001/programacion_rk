/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio8;

/**
 *
 * @author ruskakimadze
 */
public class Coche extends Vehiculo{
    //atributos
    private boolean aireEncendido;
    
    public Coche() {
        super();
        this.aireEncendido = false;
    }

    //constructores
    public Coche(int velocidad, boolean aireEncendido) {    
        super(velocidad);
        this.aireEncendido = aireEncendido;
    }

    //metodos    
    //getters y setters
    
    public boolean isAireEncendido(){
        return aireEncendido;
    }

    public void setAireEncendido(boolean aireEncendido) {
        this.aireEncendido = aireEncendido;
    }
    

    public void encenderAire() {
        if(!this.aireEncendido){
            this.aireEncendido = true;
            System.out.println("El coche ha encendido el aire. La velocidad se reduce");
            super.setVelocidad(super.getVelocidad() - 10);
        }else{
            System.out.println("El aire ya está encendido.");
        }
    }
    
    //metodos abstractos
    @Override
    public void mostrarMovimiento() {
        System.out.println("El coche está circulando a " + super.getVelocidad() +" km/h");
    }
    //toString

    @Override
    public String toString() {
        return super.toString() + " y el aire encedido es: " + this.aireEncendido;
    }
    
    
}
