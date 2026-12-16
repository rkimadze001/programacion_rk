/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio6;

/**
 *
 * @author ruskakimadze
 */
public class Libro implements Transformable{
    //atributos
    private String titulo;
    private String autor;
    private String genero;

    //constructores
    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.genero = "";
    }

    public Libro(String titulo, String autor, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
    }

    //metodos
    //getters y setters

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    //los metodos de interface
    @Override
    public String concatenarTodo() {
        return this.titulo + "#" + this.autor + "#" + this.genero;
    }

    @Override
    public String obtenerIniciales() {
        String iniciales = "";
        if (!this.titulo.isEmpty()) {
            iniciales += this.titulo.charAt(0);
        }
        if (!this.autor.isEmpty()) {
            iniciales += this.autor.charAt(0);
        }
        if (!this.genero.isEmpty()) {
            iniciales += this.genero.charAt(0);
        }
        return iniciales;
    }

    @Override
    public void contarVocales() {
        String todo = (this.titulo + this.autor + this.genero).toLowerCase();
        String vocales = "aeiouáéíóúü";
        int contador = 0;
        
        for (int i = 0; i < todo.length(); i++) {
            if (vocales.indexOf(todo.charAt(i)) != -1) {
                contador++;
            }
        }
        System.out.println("El libro " + this.titulo + " tiene " + contador + " vocales");
    }

    @Override
    public String obtenerCadenaMasLarga() {
        String masLarga = this.titulo;
        if (this.autor.length() > masLarga.length()) {
            masLarga = this.autor;
        }
        if (this.genero.length() > masLarga.length()) {
            masLarga = this.genero;
        }
        return masLarga;
    }

    @Override
    public boolean buscarCadena(String cadena) {
        return this.titulo.equals(cadena) || this.autor.equals(cadena) || this.genero.equals(cadena);
    }


    //toString

    @Override
    public String toString() {
        return "El titulo es " + this.titulo +
                "\nEl autor es " + this.autor +
                "\nEl genero es " + this.genero;
    }
}
