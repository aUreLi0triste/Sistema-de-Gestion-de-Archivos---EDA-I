/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoPilaExp;

/**
 *
 * @author aUreLi0
 */
public class PilaExpFinalizados {
    public NodoPilaExp primero, ultimo;
    
    public void apilar(Expediente expediente) {
        NodoPilaExp nuevo = new NodoPilaExp(expediente);
        nuevo.siguiente = ultimo;
        ultimo = nuevo;
    }
    
    public void mostrar() {
        NodoPilaExp actual = ultimo;
        while (actual != null) {
            System.out.println(actual.exp);
            actual = actual.siguiente;
        }
    }
    
    public boolean estaVacio() {
        return ultimo == null;
    }

    public Expediente desapilar() {
        Expediente exp;
        if (estaVacio()) {
            return null;
        } else {
            exp = ultimo.exp;
            ultimo = ultimo.siguiente;
        }
        return exp;
    }
    
  
}
