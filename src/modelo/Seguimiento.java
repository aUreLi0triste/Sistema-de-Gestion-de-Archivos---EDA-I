/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author aUreLi0
 */
public class Seguimiento {
    public Dependencia origen;
    public Dependencia destino;
    public LocalDateTime fechaHoraMovimiento;

    public Seguimiento(Dependencia origen, Dependencia destino) {
        this.origen = origen;
        this.destino = destino;
        this.fechaHoraMovimiento = LocalDateTime.now();
    }

    public String mostrar() {
        String cad = "";
        if(origen == destino){
            cad = "Origen: " + origen.nombre +
                           " --> " +
                           " @ " + fechaHoraMovimiento.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))+"\n";
        }
        else{
            cad = "Origen: " + origen.nombre +
                           " --> Destino: " + destino.nombre +
                           " @ " + fechaHoraMovimiento.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))+"\n";
        }
        return cad;
        
    }
}
