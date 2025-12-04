package com.banco.vista;

import com.banco.controlador.ControladorBancoGUI;
import com.banco.modelo.UsuarioEmpleado;
import javax.swing.JOptionPane;
import javax.swing.GroupLayout;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;

public class MenuEmpleadoGUI extends javax.swing.JFrame {
    
    private ControladorBancoGUI ctrl;
    private UsuarioEmpleado usuarioActual;

    public MenuEmpleadoGUI(ControladorBancoGUI ctrl, UsuarioEmpleado usuario) {
        this.ctrl = ctrl;
        this.usuarioActual = usuario;
        initComponents();
        this.setTitle("Menú Empleado: " + usuario.getEmpleado().getNombre());
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGestionarCitas = new javax.swing.JButton();
        btnRegistrarAtencion = new javax.swing.JButton();
        btnHistorialCitas = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnGestionarCitas.setText("Gestionar Citas de Clientes");
        btnGestionarCitas.addActionListener(this::btnGestionarCitasActionPerformed);

        btnRegistrarAtencion.setText("Registrar Atencion");
        btnRegistrarAtencion.addActionListener(this::btnRegistrarAtencionActionPerformed);

        btnHistorialCitas.setText("Historial de Citas");
        btnHistorialCitas.addActionListener(this::btnHistorialCitasActionPerformed);

        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(202, 202, 202)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnGestionarCitas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRegistrarAtencion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnHistorialCitas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(194, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(211, 211, 211))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(btnGestionarCitas)
                .addGap(35, 35, 35)
                .addComponent(btnRegistrarAtencion)
                .addGap(33, 33, 33)
                .addComponent(btnHistorialCitas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHistorialCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialCitasActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Historial Citas (TBA)");
    }//GEN-LAST:event_btnHistorialCitasActionPerformed

    private void btnGestionarCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionarCitasActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Gestionar Citas (TBA)");
    }//GEN-LAST:event_btnGestionarCitasActionPerformed

    private void btnRegistrarAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarAtencionActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Registrar Atención (TBA)");
    }//GEN-LAST:event_btnRegistrarAtencionActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        // TODO add your handling code here:
        this.dispose(); 
        new Login(ctrl).setVisible(true);
    }//GEN-LAST:event_btnCerrarSesionActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnGestionarCitas;
    private javax.swing.JButton btnHistorialCitas;
    private javax.swing.JButton btnRegistrarAtencion;
    // End of variables declaration//GEN-END:variables

}