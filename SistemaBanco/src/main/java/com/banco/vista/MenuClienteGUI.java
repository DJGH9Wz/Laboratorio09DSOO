package com.banco.vista;

import com.banco.controlador.ControladorBancoGUI;
import com.banco.modelo.UsuarioCliente;
import com.banco.modelo.Cliente;
import com.banco.modelo.Cuenta; // Para Consultar Saldo
import com.banco.modelo.Transaccion;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.GroupLayout;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;

public class MenuClienteGUI extends javax.swing.JFrame {

    private ControladorBancoGUI ctrl;
    private UsuarioCliente usuarioActual;

    public MenuClienteGUI(ControladorBancoGUI ctrl, UsuarioCliente usuario) {
        this.ctrl = ctrl;
        this.usuarioActual = usuario;
        initComponents();
        this.setTitle("Menú Cliente: " + usuario.getCliente().getNombre());
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnCrearCuenta = new javax.swing.JButton();
        btnDeposito = new javax.swing.JButton();
        btnRetiro = new javax.swing.JButton();
        btnConsultarSaldo = new javax.swing.JButton();
        btnConsultarMov = new javax.swing.JButton();
        btnRegistrarCita = new javax.swing.JButton();
        btnConsultarCitas = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnCrearCuenta.setText("Crear Cuenta");
        btnCrearCuenta.addActionListener(this::btnCrearCuentaActionPerformed);

        btnDeposito.setText("Realizar Deposito");
        btnDeposito.addActionListener(this::btnDepositoActionPerformed);

        btnRetiro.setText("Realizar Retiro");
        btnRetiro.addActionListener(this::btnRetiroActionPerformed);

        btnConsultarSaldo.setText("Consultar Saldo");
        btnConsultarSaldo.addActionListener(this::btnConsultarSaldoActionPerformed);

        btnConsultarMov.setText("Consultar Movimientos");
        btnConsultarMov.addActionListener(this::btnConsultarMovActionPerformed);

        btnRegistrarCita.setText("Registrar Cita");
        btnRegistrarCita.addActionListener(this::btnRegistrarCitaActionPerformed);

        btnConsultarCitas.setText("Ver mis Citas");
        btnConsultarCitas.addActionListener(this::btnConsultarCitasActionPerformed);

        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(168, 168, 168)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnRegistrarCita, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnConsultarMov, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnConsultarSaldo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRetiro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDeposito, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCrearCuenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnConsultarCitas, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)))
                .addContainerGap(174, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(btnCrearCuenta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDeposito)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRetiro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnConsultarSaldo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnConsultarMov)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRegistrarCita)
                .addGap(18, 18, 18)
                .addComponent(btnConsultarCitas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearCuentaActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad de Crear Cuenta Pendiente. Use MenuRegistrarCuenta si es para empleado.", "Funcionalidad Pendiente", JOptionPane.WARNING_MESSAGE);
    }//GEN-LAST:event_btnCrearCuentaActionPerformed

    private void btnConsultarMovActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarMovActionPerformed
        // TODO add your handling code here:
        try {
        // ASUMIMOS que el cliente usa su primera cuenta para las consultas
        Cuenta cuentaPrincipal = usuarioActual.getCliente().getCuentas().get(0);
        
        // 1. Llamar al Controlador para obtener los movimientos
        List<Transaccion> movimientos = ctrl.obtenerMovimientosCuenta(cuentaPrincipal);
        
        // 2. Abrir la ventana ConsultaMovimientos pasándole la lista
        new ConsultaMovimientos(ctrl, movimientos).setVisible(true);

        } catch (IndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(this, "El cliente no tiene cuentas asociadas.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar movimientos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnConsultarMovActionPerformed

    private void btnConsultarCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarCitasActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad de Consultar Citas Pendiente. No existe la Vista asociada.", "Funcionalidad Pendiente", JOptionPane.WARNING_MESSAGE);
    }//GEN-LAST:event_btnConsultarCitasActionPerformed

    private void btnDepositoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepositoActionPerformed
        // TODO add your handling code here:
        new VentanaDeposito(ctrl, usuarioActual).setVisible(true);
    }//GEN-LAST:event_btnDepositoActionPerformed

    private void btnRetiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetiroActionPerformed
        // TODO add your handling code here:
        Cliente cliente = usuarioActual.getCliente();
        Cuenta cuentaPrincipal = cliente.getCuentas().get(0);
    
        new VentanaRetiro(ctrl, cliente, cuentaPrincipal).setVisible(true);
    }//GEN-LAST:event_btnRetiroActionPerformed

    private void btnConsultarSaldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarSaldoActionPerformed
        // TODO add your handling code here:
        try {
            // Asumiendo que las clases del Modelo (Cliente, Cuenta) están disponibles y que
            // UsuarioCliente.getCliente() devuelve un objeto Cliente.
            List<Cuenta> cuentas = usuarioActual.getCliente().getCuentas();

            if (cuentas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El cliente no tiene cuentas registradas.", "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("--- Saldos de Cuentas ---\n");
            for (Cuenta c : cuentas) {
                sb.append("Cuenta #").append(c.getNumero())
                  .append(": $").append(String.format("%,.2f", c.getSaldo()))
                  .append("\n");
            }

            JOptionPane.showMessageDialog(this, sb.toString(), 
                    "Consulta de Saldo", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al consultar saldos. Verifique su Modelo: " + e.getMessage(), 
                    "Error del Sistema", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnConsultarSaldoActionPerformed

    private void btnRegistrarCitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarCitaActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this, "Funcionalidad de Registrar Cita Pendiente. No existe la Vista asociada.", "Funcionalidad Pendiente", JOptionPane.WARNING_MESSAGE);
    }//GEN-LAST:event_btnRegistrarCitaActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        // TODO add your handling code here:
        this.dispose(); 
        new Login(ctrl).setVisible(true);
    }//GEN-LAST:event_btnCerrarSesionActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnConsultarCitas;
    private javax.swing.JButton btnConsultarMov;
    private javax.swing.JButton btnConsultarSaldo;
    private javax.swing.JButton btnCrearCuenta;
    private javax.swing.JButton btnDeposito;
    private javax.swing.JButton btnRegistrarCita;
    private javax.swing.JButton btnRetiro;
    // End of variables declaration//GEN-END:variables
}