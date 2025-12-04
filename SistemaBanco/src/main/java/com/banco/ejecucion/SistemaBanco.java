/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.banco.ejecucion;

/**
 *
 * @author Windows
 */

import com.banco.modelo.*;
import com.banco.controlador.ControladorBancoGUI;
import com.banco.vista.Login;

public class SistemaBanco {

    public static void main(String[] args) {

        // Crear banco
        Banco banco = new Banco();

        // ===== DATOS DE PRUEBA OBLIGATORIOS =====

        // Cliente
        Cliente c = new Cliente(
                "70663191",
                "Ronald",
                "Av. Venezuela 123",
                "912345678",
                "ronald@gmail.com",
                "CL-0001"
        );
        banco.clientes.add(c);

        // Empleado
        Empleado e = new Empleado(
                "12345678",
                "Omar",
                "Av. Los Angeles 321",
                "987654321",
                "empleado@gmail.com",
                "EM-0001",
                "Cajero"
        );
        banco.empleados.add(e);

        // Usuarios de prueba
        banco.usuarios.add(new UsuarioCliente("cliente01", "Cliente01A", c));
        banco.usuarios.add(new UsuarioEmpleado("empleado01", "Empleado01A", e));
        banco.usuarios.add(new UsuarioAdministrador("admin01", "Admin01A"));

        // ===== CONTROLADOR DEL BANCO =====
        ControladorBancoGUI ctrl = new ControladorBancoGUI(banco);

        // ===== INICIAR LOGIN =====
        javax.swing.SwingUtilities.invokeLater(() -> {
            Login login = new Login(ctrl);
            login.setVisible(true);
        });
    }
}