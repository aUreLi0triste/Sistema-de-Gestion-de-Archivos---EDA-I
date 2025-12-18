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
public class NodoArbol {
    public Expediente elem;
    public NodoArbol izq, der;

    public NodoArbol(Expediente elem) {
        this.elem = elem;
        this.izq = null;
        this.der = null;
    }
}
