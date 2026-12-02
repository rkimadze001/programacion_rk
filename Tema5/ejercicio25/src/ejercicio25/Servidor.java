/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio25;

/**
 *
 * @author ruskakimadze
 */
public class Servidor extends Ordenador {
    //atributos
    private int tamanioMonitor;
    private String modeloTeclado;
    private String modeloRaton;
    
    //constructores
    public Servidor(){
        super();
        this.tamanioMonitor = 0;
        this.modeloRaton = "";
        this.modeloTeclado = "";
    }
    
    public Servidor(int cantidadRAM, int capacidadDiscoDuro, String modeloCPU, 
            String modeloGPU, float precio, int tamanioMonitor, String modeloTeclado,
            String modeloRaton){
        
        super(cantidadRAM,capacidadDiscoDuro,modeloCPU, modeloGPU, precio);
        this.tamanioMonitor = tamanioMonitor;
        this.modeloRaton = modeloRaton;
        this.modeloTeclado = modeloTeclado;
    }
    
    //metodos
    //getters y setters
    public void setTamanioMonitor(int tamanioMonitor){
        this.tamanioMonitor = tamanioMonitor;
    }
    
    public void setModeloTeclado(String modeloTeclado){
        this.modeloTeclado = modeloTeclado;
    }
    
    public void setModeloRaton(String modeloRaton){
        this.modeloRaton = modeloRaton;
    }
    
    public int getTamanioMonitor(){
        return this.tamanioMonitor;
    }
    
    public String getModeloTeclado(){
        return this.modeloTeclado;
    }
    
    public String getModeloRaton(){
        return this.modeloRaton;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() + "\nTamaño del monitor: " + this.tamanioMonitor +
                "\nModelo de teclado: " + this.modeloTeclado +
                "\nModelo de raton: " + this.modeloRaton;
    }
}
