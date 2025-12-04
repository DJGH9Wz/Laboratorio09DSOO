package com.banco.vista;

import com.banco.controlador.ControladorBancoGUI;
import com.banco.modelo.UsuarioAdministrador;
import javax.swing.JOptionPane;
import javax.swing.GroupLayout;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;

public class MenuAdminGUI extends javax.swing.JFrame {
    
    private ControladorBancoGUI ctrl;
    private UsuarioAdministrador usuarioActual;

    public MenuAdminGUI(ControladorBancoGUI ctrl, UsuarioAdministrador usuario) {
        this.ctrl = ctrl;
        this.usuarioActual = usuario;
        initComponents();
        this.setTitle("Menú Administrador");
        setLocationRelativeTo(null);
    }
  

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnCrearUsuario = new javax.swing.JButton();
        btnModificarUsuario = new javax.swing.JButton();
        btnEliminarUsuario = new javax.swing.JButton();
        btnGestionCitasGral = new javax.swing.JButton();
        btnAccesoCompleto = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnCrearUsuario.setText("Crear Usuario");
        btnCrearUsuario.addActionListener(this::btnCrearUsuarioActionPerformed);

        btnModificarUsuario.setText("Modificar Usuario");
        btnModificarUsuario.addActionListener(this::btnModificarUsuarioActionPerformed);

        btnEliminarUsuario.setText("Eliminar Usuario");
        btnEliminarUsuario.addActionListener(this::btnEliminarUsuarioActionPerformed);

        btnGestionCitasGral.setText("Gestionar todas las Citas");
        btnGestionCitasGral.addActionListener(this::btnGestionCitasGralActionPerformed);

        btnAccesoCompleto.setText("Parametros del Sistema");
        btnAccesoCompleto.addActionListener(this::btnAccesoCompletoActionPerformed);

        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(131, 131, 131)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnAccesoCompleto, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCrearUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnGestionCitasGral)
                        .addComponent(btnModificarUsuario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEliminarUsuario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(15, 15, 15))))
                .addContainerGap(148, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(btnCrearUsuario)
                .addGap(18, 18, 18)
                .addComponent(btnModificarUsuario)
                .addGap(18, 18, 18)
                .addComponent(btnEliminarUsuario)
                .addGap(18, 18, 18)
                .addComponent(btnGestionCitasGral)
                .addGap(18, 18, 18)
                .addComponent(btnAccesoCompleto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarUsuarioActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Eliminar Usuario (TBA)");
    }//GEN-LAST:event_btnEliminarUsuarioActionPerformed

    private void btnGestionCitasGralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionCitasGralActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Gestionar Todas las Citas (TBA)");
    }//GEN-LAST:event_btnGestionCitasGralActionPerformed

    private void btnCrearUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearUsuarioActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Crear Usuario (TBA)");
    }//GEN-LAST:event_btnCrearUsuarioActionPerformed

    private void btnModificarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarUsuarioActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Modificar Usuario (TBA)");
    }//GEN-LAST:event_btnModificarUsuarioActionPerformed

    private void btnAccesoCompletoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAccesoCompletoActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad Parámetros del Sistema (TBA)");
    }//GEN-LAST:event_btnAccesoCompletoActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        // TODO add your handling code here:
        this.dispose(); 
        new Login(ctrl).setVisible(true);
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAccesoCompleto;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnCrearUsuario;
    private javax.swing.JButton btnEliminarUsuario;
    private javax.swing.JButton btnGestionCitasGral;
    private javax.swing.JButton btnModificarUsuario;
    // End of variables declaration//GEN-END:variables
}