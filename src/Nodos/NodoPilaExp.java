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
public class NodoPilaExp {
    public Expediente exp;
    public NodoPilaExp siguiente;

    public NodoPilaExp(Expediente expediente) {
        this.exp = expediente;
        this.siguiente = null;
    }
}
