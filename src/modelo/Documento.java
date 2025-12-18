/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author aUreLi0
 */
public class Documento {
    public String descripcion;
    public String titulo;

    public Documento(String titulo, String descripcion) {
        this.descripcion = descripcion;
        this.titulo = titulo;
    }

    public String mostrar() {
        String cad = "";
        cad = titulo+
                "\nContenido: "+descripcion+"\n";
        
        return cad;
    }

}
