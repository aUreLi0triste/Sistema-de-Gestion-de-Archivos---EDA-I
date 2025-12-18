/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoArbol;

/**
 *
 * @author aUreLi0
 */
public class ArbolExpedientes {
    public NodoArbol raiz;

    public void insertar(Expediente exp) {
        raiz = insertarRec(raiz, exp);
    }

    public NodoArbol insertarRec(NodoArbol nodo, Expediente exp) {
        if (nodo == null){
            return new NodoArbol(exp);
        }
        if (exp.idExpediente < nodo.elem.idExpediente) {
            nodo.izq = insertarRec(nodo.izq, exp);
        } else {
            nodo.der = insertarRec(nodo.der, exp);
        }
        return nodo;
    }

    public Expediente buscarPorId(int id) {
        return buscarRec(raiz, id);
    }

    public Expediente buscarRec(NodoArbol nodo, int id) {
        if (nodo == null) return null;
        if (id == nodo.elem.idExpediente) return nodo.elem;
        if (id < nodo.elem.idExpediente) return buscarRec(nodo.izq, id);
        else return buscarRec(nodo.der, id);
    }
}
