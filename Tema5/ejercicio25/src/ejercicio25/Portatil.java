/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio25;

/**
 *
 * @author ruskakimadze
 */
public class Portatil extends Ordenador{
    
    //atributos
    private String marca;
    private int tamanioPantalla;
    private float peso;
    
    //constructores
    public Portatil(){
        super();
        this.marca = "";
        this.tamanioPantalla = 0;
        this.peso = 0.0f;
    }
    
    public Portatil(int cantidadRAM, int capacidadDiscoDuro, String modeloCPU, 
            String modeloGPU, float precio, String marca, int tamanioPantalla, float peso){
        super(cantidadRAM,capacidadDiscoDuro,modeloCPU, modeloGPU, precio);        
        this.marca = marca;
        this.tamanioPantalla = tamanioPantalla;
        this.peso = peso;
    }
    
    //metodos
    //getters y setters
    public void setMarca(String marca){
        this.marca = marca;
    }
    
    public void setTamanioPantalla(int tamanioPantalla){
        this.tamanioPantalla = tamanioPantalla;
    }
    
    public void setPeso (float peso){
        this.peso = peso;
    }

    public String getMarca(){
        return this.marca;
    }
    
    public int getTamanioPantalla(){
        return this.tamanioPantalla;
    }
    
    public float getPeso(){
        return this.peso;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() + "\nMarca: " + this.marca +
                "\nTamaño de pantalla: " + this.tamanioPantalla +
                "\nPeso: " + this.peso;
    }
}
