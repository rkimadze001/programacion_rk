/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio22;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 *
 * @author ruskakimadze
 */
public class Ejercicio22 {
    //declarar y inicializar variables globales y un constante
    final static String ACCEPTAR = "yes";
    final static String DENIAL = "no";
    static boolean ventaRealizada = false;

    /**
     * El metodo que pide al usuario en numero entero y devolve este valor
     * @return 
     */
    public static int pedirNumeroEntero() {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextInt();
    }
    
    /**
     * El metodo que pide al usuario cadena y devolve este valor
     * @return 
     */
    public static String pedirRespuesta() {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextLine();
    }

    /**
     * El metodo boolean pasamos objeto mascota y candidad entrada, luego el metodo comproba si mascota tiene stock 
     * y devolva true o false
     * @param cantidadEntrada
     * @param mascota
     * @return 
     */
    public static boolean esStock(int cantidadEntrada, Mascota mascota) {
        return cantidadEntrada <= mascota.getStock();
    }

    /**
     * El metodo para mostrar menu depende de los tres objetos que pasamos
     * @param mascota1
     * @param mascota2
     * @param mascota3 
     */
    public static void mostrarMenu(Mascota mascota1, Mascota mascota2, Mascota mascota3) {
        System.out.println("-- Bienvenido a mi Tienda de Mascotas --");
        System.out.println("Pulse 1 para comprar " + mascota1.getNombre() + " cuyo precio es de "
                + mascota1.getPrecio() + " euros y el stock es de " + mascota1.getStock() + " unidades.");
        System.out.println("Pulse 2 para comprar " + mascota2.getNombre() + " cuyo precio es de "
                + mascota2.getPrecio() + " euros y el stock es de " + mascota2.getStock() + " unidades.");
        System.out.println("Pulse 3 para comprar " + mascota3.getNombre() + " cuyo precio es de "
                + mascota3.getPrecio() + " euros y el stock es de " + mascota3.getStock() + " unidades.");

    }

    /**
     * El metodo para mostrar resultado depende a que numero de menu va a elegir usuario
     * @param numeroMenu
     * @param mascota1
     * @param mascota2
     * @param mascota3
     * @return 
     */
    public static float mostrarResultado(int numeroMenu, Mascota mascota1, Mascota mascota2, Mascota mascota3) {
        float precioTotal = 0;

        switch (numeroMenu) {
            case 1:
                precioTotal += generarResultado(mascota1);
                break;
            case 2:
                precioTotal += generarResultado(mascota2);
                break;
            case 3:
                precioTotal += generarResultado(mascota3);
                break;
            default:
                System.out.println("Por favor elige Mascota, pulsa numero entre 1 y 3");
        }

        return precioTotal;
    }

    /**
     * El metodo para generar resultado de compra el que pasamos objeto y devolve precio de compra
     * @param mascota
     * @return 
     */
    public static float generarResultado(Mascota mascota) {
        System.out.println("He elegido comprar " + mascota.getNombre());
        System.out.println("¿Cuántas unidades desea?");
        int cantidad = pedirNumeroEntero();
        float precioTotal = 0;

        if (esStock(cantidad, mascota)) {
            mascota.reducirStock(cantidad);
            System.out.println("Venta Realizada con éxito.");
            ventaRealizada = true;
            precioTotal = mascota.calcularPrecio(cantidad);
        } else {
            System.out.println("Lo sentimos, solo tenemos disponibles " + mascota.getStock() + " unidades.");
        }

        return precioTotal;

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //crear tres objetos a calse Mascota
        Mascota peces = new Mascota("Peces", 10, 40);
        Mascota tortugas = new Mascota("Tortugas", 4, 8);
        Mascota canarios = new Mascota("Canarios", 15, 4);
        
        int numeroMenu;
        String respuesta = ACCEPTAR;
        float totalPrecio = 0.0f;

        //bucle para combinar todos los metodos
        do {
            ventaRealizada = false;
            
            if (respuesta.equalsIgnoreCase(ACCEPTAR)) {

                mostrarMenu(peces, tortugas, canarios);
                try {
                    numeroMenu = pedirNumeroEntero();

                    totalPrecio += mostrarResultado(numeroMenu, peces, tortugas, canarios);
                    
                } catch (InputMismatchException e) {
                    System.out.println("Por favor entra solo numero");
                }
                if (ventaRealizada) {
                    System.out.println("¿Desea comprar otro producto? (yes/no)");
                    respuesta = pedirRespuesta();
                }

            } else {
                System.out.println("Por favor entra sí o no quieres otro operacion!");
                respuesta = pedirRespuesta();
            }
        } while (!respuesta.equalsIgnoreCase(DENIAL));
        
        //mostramos total precio y mensage final
        System.out.println("El total de su compra asciende a " + totalPrecio + " Euros.");
        System.out.println("Muchas gracias. Vuelva cuando quiera.");
    }

}
