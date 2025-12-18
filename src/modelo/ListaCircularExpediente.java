/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoCircular;


/**
 *
 * @author aUreLi0
 */
public class ListaCircularExpediente {
    public NodoCircular ultimo;

    public ListaCircularExpediente() {
        this.ultimo = null;
    }

    public NodoCircular getUltimo() {
        return ultimo;
    }

    
    public void agregar(Expediente exp) {
        NodoCircular nuevo = new NodoCircular(exp);
        
        if (ultimo == null) {
            ultimo = nuevo;
            nuevo.siguiente = nuevo;
        } else {
            nuevo.siguiente = ultimo.siguiente;
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
    }
    
    
    public void OrdenarPrioridad(){
        
        if(ultimo == null || ultimo.siguiente == ultimo) return;
        
        boolean intercambio = true;

        while (intercambio) {
            intercambio = false;
            NodoCircular actual = ultimo.siguiente; // nodo inicial
            NodoCircular siguiente = actual.siguiente;

            // Recorrer hasta que el siguiente vuelva a ser el primero
            while (siguiente != ultimo.siguiente) {
                Expediente e1 = actual.elemento;
                Expediente e2 = siguiente.elemento;

                if (e1.prioridad > e2.prioridad) {
                    // Intercambio de elementos
                    Expediente temp = actual.elemento;
                    actual.elemento = siguiente.elemento;
                    siguiente.elemento = temp;

                    intercambio = true;
                }

                actual = actual.siguiente;
                siguiente = actual.siguiente;
            }
        }
        
    }
    
    
    public void PasarACola(Dependencia c1){
        
        if (ultimo == null) {
            return;
        }
            NodoCircular actual = ultimo.siguiente;
            boolean primera = true;

            while (actual != ultimo.siguiente || primera) {
                primera = false;
                Expediente e = actual.elemento;
                
                if(!e.ingresado){
                    e.setIngresado(true); //para poder verifica al momento de entrar a mesa de partes
                    c1.encolar(e); //encolado!!
                }
 
                actual = actual.siguiente;
            }
    }
    

        
}

    


