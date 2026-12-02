/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio30;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class Test {

    /**
     * El metodo para pedir numero entero al usuario y devolver este valor
     * @return 
     */
    public static int pedirNumeroEntero(){
        Scanner entrada = new Scanner(System.in);
        return entrada.nextInt();
    }
    
    /**
     * El metodo para pedir cadena al usuario y deveolver este valor
     * @return 
     */
    public static String pedirCadena(){
        Scanner entrada = new Scanner(System.in);
        return entrada.nextLine();
    }
    
    
    /**
     * El metodo para control que usuario entra dia entre 1 y 31 y devolver dia
     * @return 
     */
    public static int pedirDia(){
        int dia;
        do{
            System.out.println("Dia: ");
            dia = pedirNumeroEntero();
            if(dia<1 || dia>31){
                System.out.println("Dia tiene que ser entre 1 y 31!");
            }
        }while(dia<1 || dia>31);
        return dia;
    }
    
    
    /**
     * El metodo para pedir mes al usuario y controla si entra entre 1 y 12 , luego devolve este valor
     * @return 
     */
    public static int pedirMes(){
        int mes;
        do{
            System.out.println("Mes: ");
            mes = pedirNumeroEntero();
            if(mes<1 || mes>12){
                System.out.println("Mes tiene que ser entre 1 y 12!");
            }
        }while(mes<1 || mes>12);
        return mes;
    }
    
    /**
     * El metodo para controla que usuario entra año entre 1900 y 2016 y devolve valor de anio
     * @return 
     */
    public static int pedirAnio(){
        int anio;
        do{
            System.out.println("Anio: ");
            anio = pedirNumeroEntero();
            if(anio<1900 || anio>2016){
                System.out.println("Anio tiene que ser entre 1900 y 2016!");
            }
        }while(anio<1900 || anio>2016);
        return anio;
    }
    
    /**
     * El metodo para controla que usuario entra horas entre 0 y 23 y devolve este valor
     * @return 
     */
    public static int pedirHora(){
        int hora;
        do{
            System.out.println("Hora: ");
            hora = pedirNumeroEntero();
            if(hora<0 || hora>23){
                System.out.println("Hora tiene que ser entre 0 y 23!");
            }
        }while(hora<0 || hora>23);
        return hora;
    }
    
    /**
     * El metodo para comproba si uausrio entra valor de minutos entre 0 y 59 y devolva este valor
     * @return 
     */
    public static int pedirMinuto(){
        int minuto;
        do{
            System.out.println("Minuto: ");
            minuto = pedirNumeroEntero();
            if(minuto<0 || minuto>59){
                System.out.println("Minuto tiene que ser entre 0 y 59!");
            }
        }while(minuto<0 || minuto>59);
        return minuto;
    }
    
    
    /**
     * El metodo para crear objeto examen con metodos anterior y devolva estre objeto
     * @return 
     */
    public static Examen crearExamen(){
        String nombreAsignatura;
        int aula, dia, mes, anio, hora, minuto;
        
        System.out.println("Introduzca datos para crear Examen: ");
        System.out.println("Nombre de la asignatura: ");
        nombreAsignatura = pedirCadena();
        System.out.println("Aula: ");
        aula = pedirNumeroEntero();
        
        System.out.println("Fecha del examen: ");
        dia = pedirDia();
        mes = pedirMes();
        anio = pedirAnio();
        
        System.out.println("Hora del examen: ");
        hora = pedirHora();
        minuto = pedirMinuto();
        
        Fecha fecha = new Fecha(dia, mes, anio);
        Hora horaExamen = new Hora(hora, minuto);
        
        return new Examen(nombreAsignatura, aula, fecha, horaExamen);
    }
    
    
    
    public static void main(String[] args) {
        //crear tres objetos de examen
        System.out.println("--- Examen 1 ---");
        Examen examen1 = crearExamen();
        
        System.out.println("--- Examen 2 ---");
        Examen examen2 = crearExamen();
        
        System.out.println("--- Examen 1 ---");
        Examen examen3 = crearExamen();
        
        //mostrar los 3 examenes
        System.out.println("\n--- Examen 1 ---\n" + examen1);
        System.out.println("\n--- Examen 2 ---\n" + examen2);
        System.out.println("\n--- Examen 3 ---\n" + examen3);
    }
    
}
