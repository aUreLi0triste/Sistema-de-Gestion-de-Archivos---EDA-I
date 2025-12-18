/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;

import Nodos.NodoCircular;
import Nodos.NodoExpediente;
import java.awt.event.ActionEvent;
import java.awt.event.FocusListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Administrador;
import modelo.Dependencia;
import modelo.Expediente;
import modelo.ListaCircularExpediente;

/**
 *
 * @author aUreLi0
 */
public class RegistrarMovimiento extends javax.swing.JFrame {

    private Administrador admin;
    private DefaultTableModel modeloTabla;
    private final String[] COLUMNS = new String[]{
        "Mesa de Partes", "Secretaria Acedemica", "Direccion Academica", "Facultad", "Atencion al Cliente"};
    private final String[] COLUMNS2 = new String[]{
        "ID", "Prioridad"};

    /**
     * Creates new form RegistrarMovimiento
     */
    public RegistrarMovimiento(Administrador admin) {
        initComponents();
        this.admin = admin;
        this.admin.IngresarAMesaPartes();
        actualizarTablaColas();
        actualizarTablaPendientes();
        configurarDefaultButtons();

    }
    
    //Ahora funcionan con ENTER
    private void configurarDefaultButtons() {
        FocusListener listener = new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (e.getSource() instanceof JButton) {
                    getRootPane().setDefaultButton((JButton) e.getSource());
                }
            }
        };

        botonMesaPartes.addFocusListener(listener);
        botonSecretaria.addFocusListener(listener);
        botonDireccion.addFocusListener(listener);
        botonFacultad.addFocusListener(listener);
        botonAtender.addFocusListener(listener);
        btnCerrar.addFocusListener(listener);

    }

    public void actualizarTablaColas() {
        modeloTabla = new DefaultTableModel();
        tablaMovimientos.setModel(modeloTabla);

        for (String col : COLUMNS) {
            modeloTabla.addColumn(col);
        }

        NodoExpediente mp = admin.mesaPartes.frente;
        NodoExpediente sec = admin.secretaria.frente;
        NodoExpediente dir = admin.direccion.frente;
        NodoExpediente fac = admin.facultad.frente;
        NodoExpediente at = admin.atencion.frente;

        while (mp != null || sec != null || dir != null || fac != null || at != null) {
            String[] fila = new String[COLUMNS.length];
            fila[0] = (mp != null) ? String.valueOf("ID:" + mp.elemento.idExpediente) : "";
            fila[1] = (sec != null) ? String.valueOf("ID:" + sec.elemento.idExpediente) : "";
            fila[2] = (dir != null) ? String.valueOf("ID:" + dir.elemento.idExpediente) : "";
            fila[3] = (fac != null) ? String.valueOf("ID:" + fac.elemento.idExpediente) : "";
            fila[4] = (at != null) ? String.valueOf("ID:" + at.elemento.idExpediente) : "";
            modeloTabla.addRow(fila);

            mp = (mp != null) ? mp.siguiente : null;
            sec = (sec != null) ? sec.siguiente : null;
            dir = (dir != null) ? dir.siguiente : null;
            fac = (fac != null) ? fac.siguiente : null;
            at = (at != null) ? at.siguiente : null;
        }
    }

    public void actualizarTablaPendientes() {
        DefaultTableModel modeloPendientes = new DefaultTableModel();
        modeloPendientes.addColumn("ID");
        modeloPendientes.addColumn("Prioridad");
        tablaAlertas.setModel(modeloPendientes); // Asegúrate de que tablaPendientes exista

        ListaCircularExpediente lista = admin.listaAlertas;
        NodoCircular actual = (lista.getUltimo() != null) ? lista.getUltimo().siguiente : null;
        NodoCircular fin = lista.getUltimo();
        boolean primera = true;

        if (actual == null) {
            return; // No hay expedientes
        }
        while (primera || actual != fin.siguiente) {
            Expediente e = actual.elemento;
            if (!e.estaFinalizado) {
                String prioridadStr = switch (e.prioridad) {
                    case 1 ->
                        "Alta";
                    case 2 ->
                        "Media";
                    case 3 ->
                        "Baja";
                    default ->
                        "Desconocida";
                };

                modeloPendientes.addRow(new Object[]{e.idExpediente, prioridadStr});
            }

            actual = actual.siguiente;
            primera = false;
        }
    }

    private void agregarDatosDesdeCola(Dependencia cola, String nombreCola, DefaultTableModel modelo) {
        if (admin == null) {
            JOptionPane.showMessageDialog(null, "ERROR: Admin no inicializado.");
            return;
        }

        NodoExpediente aux = cola.frente;
        while (aux != null) {
            Expediente exp = aux.elemento;
            modelo.addRow(new Object[]{nombreCola, exp.idExpediente});
            aux = aux.siguiente;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablaMovimientos = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        btnCerrar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaAlertas = new javax.swing.JTable();
        lblTitulo1 = new javax.swing.JLabel();
        botonMesaPartes = new javax.swing.JButton();
        botonSecretaria = new javax.swing.JButton();
        botonDireccion = new javax.swing.JButton();
        botonFacultad = new javax.swing.JButton();
        botonAtender = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tablaMovimientos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5"
            }
        ));
        jScrollPane1.setViewportView(tablaMovimientos);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("ALERTA DE EXPEDIENTES PENDIENTES");

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        tablaAlertas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tablaAlertas);

        lblTitulo1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTitulo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo1.setText("REGISTRO DE MOVIMIENTOS");

        botonMesaPartes.setText("A Secretaria");
        botonMesaPartes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonMesaPartesActionPerformed(evt);
            }
        });

        botonSecretaria.setText("A Direccion");
        botonSecretaria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonSecretariaActionPerformed(evt);
            }
        });

        botonDireccion.setText("A Facultad");
        botonDireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonDireccionActionPerformed(evt);
            }
        });

        botonFacultad.setText("A Atención");
        botonFacultad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonFacultadActionPerformed(evt);
            }
        });

        botonAtender.setText("Finalizar trámites");
        botonAtender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAtenderActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblTitulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(264, 264, 264))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 698, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGap(15, 15, 15)
                                        .addComponent(botonMesaPartes)
                                        .addGap(51, 51, 51)
                                        .addComponent(botonSecretaria)
                                        .addGap(45, 45, 45)
                                        .addComponent(botonDireccion)
                                        .addGap(42, 42, 42)
                                        .addComponent(botonFacultad)
                                        .addGap(48, 48, 48)
                                        .addComponent(botonAtender)))
                                .addGap(18, 18, 18)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(btnCerrar))
                .addContainerGap(7, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCerrar)
                    .addComponent(botonDireccion)
                    .addComponent(botonSecretaria)
                    .addComponent(botonFacultad)
                    .addComponent(botonAtender)
                    .addComponent(botonMesaPartes))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void botonMesaPartesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonMesaPartesActionPerformed
        if (!admin.mesaPartes.estaVacia()) {
            admin.mesaPartes.destinoExpediente(admin.secretaria);
            actualizarTablaColas();
            actualizarTablaPendientes();
        } else {
            JOptionPane.showMessageDialog(null, "No hay trámites por mover");
        }
    }//GEN-LAST:event_botonMesaPartesActionPerformed

    private void botonSecretariaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonSecretariaActionPerformed
        if (!admin.secretaria.estaVacia()) {
            admin.secretaria.destinoExpediente(admin.direccion);
            actualizarTablaColas();
            actualizarTablaPendientes();
        } else {
            JOptionPane.showMessageDialog(null, "No hay trámites por mover");
        }


    }//GEN-LAST:event_botonSecretariaActionPerformed

    private void botonDireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonDireccionActionPerformed

        if (!admin.direccion.estaVacia()) {
            admin.direccion.destinoExpediente(admin.facultad);
            actualizarTablaColas();
            actualizarTablaPendientes();
        } else {
            JOptionPane.showMessageDialog(null, "No hay trámites por mover");
        }

    }//GEN-LAST:event_botonDireccionActionPerformed

    private void botonFacultadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonFacultadActionPerformed

        if (!admin.facultad.estaVacia()) {
            admin.facultad.destinoExpediente(admin.atencion);
            actualizarTablaColas();
            actualizarTablaPendientes();
        } else {
            JOptionPane.showMessageDialog(null, "No hay trámites por mover");
        }


    }//GEN-LAST:event_botonFacultadActionPerformed

    private void botonAtenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAtenderActionPerformed
        // Verifica si hay trámites en la cola de atención
        if (admin.atencion.estaVacia()) {
            JOptionPane.showMessageDialog(this, "No hay trámites por atender.");
            return;
        }

        Expediente expedienteAtendido = admin.atencion.decolar();

        // Marca como finalizado y registra fecha
        expedienteAtendido.estaFinalizado = true;
        expedienteAtendido.fechaFin = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        // Agrega a la pila de finalizados
        admin.pilaFinalizados.apilar(expedienteAtendido);

        // admin.listaAlertas.insertar(expedienteAtendido);
        JOptionPane.showMessageDialog(this, "Trámite ID " + expedienteAtendido.idExpediente + " finalizado.");

        actualizarTablaColas();
        actualizarTablaPendientes();
    }//GEN-LAST:event_botonAtenderActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAtender;
    private javax.swing.JButton botonDireccion;
    private javax.swing.JButton botonFacultad;
    private javax.swing.JButton botonMesaPartes;
    private javax.swing.JButton botonSecretaria;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTitulo1;
    private javax.swing.JTable tablaAlertas;
    private javax.swing.JTable tablaMovimientos;
    // End of variables declaration//GEN-END:variables
}
