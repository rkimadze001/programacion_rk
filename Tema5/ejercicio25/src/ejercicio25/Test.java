/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio25;

import java.util.Scanner;

/**
 *
 * @author RusudanKimadze
 */
public class Test {
    
    /**
     * El metodo para pedir numero entero a usuario y devolver este valor.
     * @return 
     */
    public static int pedirNumeroEntero() {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextInt();
    }

    /**
     * El metodo para pedir cadena a usuario y devolver este valor.
     * @return 
     */
    public static String pedirCadena() {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextLine();
    }

    /**
     * El metodo para pedir numero decimal a usuario y devolver este valor.
     * @return 
     */
    public static float pedirNumeroDecimal() {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextFloat();
    }
    
    /**
     * el metodo para mostrar menu de cpus
     */
    public static void mostrarMenu() {
        System.out.println("Elige modelo de procesador: ");
        System.out.println("1. AMD Ryzen 7"
                + "\n2. AMD Ryzen 9"
                + "\n3. Intel Core Ultra 7"
                + "\n4. Intel Core Ultra 5");
    }
    
    /**
     * el metodo para pedir capacidad de disco duro a usuario y controla el valor
     * @return 
     */
    public static int pedirDiscoDuro() {
        int discoDuro;
        do {
            System.out.println("Capacidad de disco duro: ");
            discoDuro = pedirNumeroEntero();
            if (discoDuro % 5 != 0) {
                System.out.println("Por favor entra capacidad que es multiplo de 5!");
            }
        } while (discoDuro % 5 != 0);
        return discoDuro;
    }
    
    
    /**
     * el metodo que muestra al usuario el menu de procesadores y dar opcion para elegir
     * @return 
     */
    public static String pedirModeloCPU() {
        int numeroMenu;
        String modeloCPU = "";
        boolean elegido = false;

        do {
            mostrarMenu();
            numeroMenu = pedirNumeroEntero();

            switch (numeroMenu) {
                case 1:
                    modeloCPU = "AMD Ryzen 7";
                    break;
                case 2:
                    modeloCPU = "AMD Ryzen 9";
                    break;
                case 3:
                    modeloCPU = "Intel Core Ultra 7";
                    break;
                case 4:
                    modeloCPU = "Intel Core Ultra 5";
                    break;
                default:
                    System.out.println("Por favor entra un numero entre 1 y 4");
            }
            if (numeroMenu > 0 && numeroMenu < 5) {
                elegido = true;
            }
        } while (elegido == false);

        return modeloCPU;
    }
    
    /**
     * el metodo para pedir el precio a usuario y controla que es mas de 0
     * @return 
     */
    public static float pedirPrecio() {
        float precio;
        do {
            System.out.println("Ahora entra precio: ");
            precio = pedirNumeroDecimal();
            if (precio <= 0) {
                System.out.println("Precio tiene que ser mayor que 0!");
            }
        } while (precio <= 0);
        return precio;
    }
    
    /**
     * El metodo para pedir el tamanio de la monitor al usuario y controla que es mayor que 14
     * @return 
     */
    public static int pedirTamanioMonitor() {
        int tamanioMonitor;
        do {
            System.out.println("Tamaño del monitor: ");
            tamanioMonitor = pedirNumeroEntero();
            if (tamanioMonitor <= 14) {
                System.out.println("Tamaño del monitor tiene que ser mayor que 14!");
            }
        } while (tamanioMonitor <= 14);
        return tamanioMonitor;
    }

    /**
     * El meotodo para crear objeto servidor depende a los valores que entra usuario
     * @return 
     */
    public static Servidor crearServidor() {
        int ram, discoDuro, tamanioMonitor;
        String modeloCPU, modeloGPU, modeloTeclado, modeloRaton;
        float precio;

        System.out.println("Introduzca datos para crear Servidor: ");
        System.out.println("Cantidad de RAM: ");
        ram = pedirNumeroEntero();
        discoDuro = pedirDiscoDuro();
        modeloCPU = pedirModeloCPU();
        System.out.println("Modelo de GPU: ");
        modeloGPU = pedirCadena();
        precio = pedirPrecio();
        tamanioMonitor = pedirTamanioMonitor();
        System.out.println("Modelo de teclado: ");
        modeloTeclado = pedirCadena();
        System.out.println("Modelo de raton: ");
        modeloRaton = pedirCadena();

        return new Servidor(ram, discoDuro, modeloCPU, modeloGPU, precio,
                tamanioMonitor, modeloTeclado, modeloRaton);
    }

    /**
     * El meotodo para crear objeto portatil depende a los valores que entra usuario
     * @return 
     */
    public static Portatil crearPortatil() {
        int ram, discoDuro, tamanioPantalla;
        String modeloCPU, modeloGPU, marca;
        float precio, peso;

        System.out.println("Introduzca datos para crear Portatil: ");
        System.out.println("Cantidad de RAM: ");
        ram = pedirNumeroEntero();
        discoDuro = pedirDiscoDuro();
        modeloCPU = pedirModeloCPU();
        System.out.println("Modelo de GPU: ");
        modeloGPU = pedirCadena();
        precio = pedirPrecio();
        System.out.println("Marca: ");
        marca = pedirCadena();
        System.out.println("Tamaño de pantalla: ");
        tamanioPantalla = pedirNumeroEntero();
        System.out.println("Peso: ");
        peso = pedirNumeroDecimal();

        return new Portatil(ram, discoDuro, modeloCPU, modeloGPU, precio,
                marca, tamanioPantalla, peso);
    }

    public static void main(String[] args) {
        //2 servidores y 2 portatiles con constructor con parametros
        Servidor servidor1 = crearServidor();
        Servidor servidor2 = crearServidor();
        Portatil portatil1 = crearPortatil();
        Portatil portatil2 = crearPortatil();

        //1 servidor con constructor por defecto y setters
        Servidor servidor3 = new Servidor();
        System.out.println("Introduzca datos para crear Servidor: ");
        System.out.println("Cantidad de RAM: ");
        servidor3.setCantidadRAM(pedirNumeroEntero());
        //disco duro
        servidor3.setCapacidadDiscoDuro(pedirDiscoDuro());
        //CPU
        servidor3.setModeloCPU(pedirModeloCPU());
        
        System.out.println("Modelo de GPU: ");
        servidor3.setModeloGPU(pedirCadena());
        //precio
        servidor3.setPrecio(pedirPrecio());
        //tamanio
        servidor3.setTamanioMonitor(pedirTamanioMonitor());
        
        System.out.println("Modelo de teclado: ");
        servidor3.setModeloTeclado(pedirCadena());
        System.out.println("Modelo de raton: ");
        servidor3.setModeloRaton(pedirCadena());

        //1 portatil con constructor por defecto y setters
        Portatil portatil3 = new Portatil();
        System.out.println("Introduzca datos para crear Portatil: ");
        System.out.println("Cantidad de RAM: ");
        portatil3.setCantidadRAM(pedirNumeroEntero());
        //discoduro
        portatil3.setCapacidadDiscoDuro(pedirDiscoDuro());
        //cpu
        portatil3.setModeloCPU(pedirModeloCPU());
        
        System.out.println("Modelo de GPU: ");
        portatil3.setModeloGPU(pedirCadena());
        //precio
        portatil3.setPrecio(pedirPrecio());
        
        System.out.println("Marca: ");
        portatil3.setMarca(pedirCadena());
        
        System.out.println("Tamaño de pantalla: ");
        portatil3.setTamanioPantalla(pedirNumeroEntero());
        System.out.println("Peso: ");
        portatil3.setPeso(pedirNumeroDecimal());

        //mostrar los 6 objetos
        System.out.println("\n--- Servidor 1 ---\n" + servidor1);
        System.out.println("\n--- Servidor 2 ---\n" + servidor2);
        System.out.println("\n--- Servidor 3 ---\n" + servidor3);
        System.out.println("\n--- Portatil 1 ---\n" + portatil1);
        System.out.println("\n--- Portatil 2 ---\n" + portatil2);
        System.out.println("\n--- Portatil 3 ---\n" + portatil3);
    }

}
