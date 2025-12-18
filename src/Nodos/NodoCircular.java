/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Nodos;

import modelo.Expediente;

/**
 *
 * @author aUreLi0
 */
public class NodoCircular {
    public Expediente elemento;
    public NodoCircular siguiente;

    public NodoCircular(Expediente elemento) {
        this.elemento = elemento;
        this.siguiente = null;
    }
}
