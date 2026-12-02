/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio25;

/**
 *
 * @author ruskakimadze
 */
public class Ordenador {
    //atributos
    private int cantidadRAM;
    private int capacidadDiscoDuro;
    private String modeloCPU;
    private String modeloGPU;
    private float precio;
    
    
    //constructores
    public Ordenador(){
        this.cantidadRAM = 0;
        this.capacidadDiscoDuro = 0;
        this.modeloCPU = "";
        this.modeloGPU = "";
        this.precio = 0.0f;
    }
    
    public Ordenador(int cantidadRAM, int capacidadDiscoDuro, String modeloCPU, 
            String modeloGPU, float precio){
        this.cantidadRAM = cantidadRAM;
        this.capacidadDiscoDuro = capacidadDiscoDuro;
        this.modeloCPU = modeloCPU;
        this.modeloGPU = modeloGPU;
        this.precio = precio;
    }
    
    //metodos
    //getters y setters
    public void setCantidadRAM(int cantidadRAM){
        this.cantidadRAM = cantidadRAM;
    }
    
    public void setCapacidadDiscoDuro(int capacidadDiscoDuro){
        this.capacidadDiscoDuro = capacidadDiscoDuro;
    }
    
    public void setModeloCPU(String modeloCPU){
        this.modeloCPU = modeloCPU;
    }
    
    public void setModeloGPU(String modeloGPU){
        this.modeloGPU = modeloGPU;
    }
    
    public void setPrecio(float precio){
        this.precio = precio;
    }
    
    public int getCantidadRAM(){
        return this.cantidadRAM;
    }
    
    public int getCapacidadDiscoDuro(){
        return this.capacidadDiscoDuro;
    }
    
    public String getModeloCPU(){
        return this.modeloCPU;
    }
    
    public String getModeloGPU(){
        return this.modeloGPU;
    }
    
    public float getPrecio(){
        return this.precio;
    }
    
    
    //toString
    @Override
    public String toString(){
        return "Cantidad De RAM: " + this.cantidadRAM +
                "\nCapacidad de disco duro: " + this.capacidadDiscoDuro +
                "\nModelo de CPU: " + this.modeloCPU +
                "\nModelo de GPU: " + this.modeloGPU +
                "\nPrecio: " + this.precio;
    }
}
