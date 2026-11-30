/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio23;

/**
 * Programa; Crea dos clases dependiente y superclase Vehiculo y 
 * luego muestra objetos creandoles en este clases.
 * @author RusudanKimadze
 */
public class test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //crear objetos con constructores parametrizados
        Taxi taxi1 = new Taxi("106RKM", "Prius", 196, 12890);
        Autobus autobus1 = new Autobus("001RKM", "CapaCity", 360,  45);
        
        
        //ojetos con constructes por defecto
        Taxi taxi2 = new Taxi();
        Autobus autobus2 = new Autobus();
        
        
       //passamos parametros a objeto taxi
       taxi2.setMatricula("111RKM");
       taxi2.setModelo("Model Y");
       taxi2.setPotenciaCV(200);
       taxi2.setNumeroLicencia(15000);
       
       //passamos parametros a objeto autobus
       autobus2.setMatricula("333RKI");
       autobus2.setModelo("CapaCity2");
       autobus2.setPotenciaCV(400);
       autobus2.setNumeroPlazas(50);

       //imprimimos todos los objetos 
       System.out.println("=============================");
       System.out.println("            Taxi 1           ");
       System.out.println("=============================");
       System.out.println(taxi1.toString());
       
       System.out.println("=============================");
       System.out.println("            Taxi 2           ");
       System.out.println("=============================");
       System.out.println(taxi2.toString());

       
       System.out.println("=============================");
       System.out.println("           Autobus 1         ");
       System.out.println("=============================");
       System.out.println(autobus1.toString());
       
       System.out.println("=============================");
       System.out.println("           Autobus 1         ");
       System.out.println("=============================");
       System.out.println(autobus2.toString());
    }
    
}
