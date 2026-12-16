/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio8;

/**
 * Programa: crea una clase llamada Vehiculo que contenga un atributo 
 * velocidad y el método abstracto mostrarMovimiento. Ademas crea 
 * dos clases que hereden deVehiculo.
 * @author ruskakimadze
 */
public class Test {
    
    public static void procesarVehiculo(Vehiculo vehiculo){
        if(vehiculo instanceof Coche){
            ((Coche) vehiculo).encenderAire();
            vehiculo.mostrarMovimiento();
        }else if(vehiculo instanceof Moto){
            ((Moto) vehiculo).hacerCaballito();
            vehiculo.mostrarMovimiento();
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //crear objetos de Coche y Moto
       
        Vehiculo coche1 = new Coche(200, false);
        Vehiculo moto1 = new Moto(200, false);
        
        //llamar el metodo y pasamos nuestro dos objetos
        System.out.println("================ Coche ===================");
        procesarVehiculo(coche1);
        
        System.out.println("\n================ Moto ===================");
        procesarVehiculo(moto1);
    }
    
}
