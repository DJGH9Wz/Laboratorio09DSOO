/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.modelo;

/**
 *
 * @author Windows
 */
import java.util.ArrayList;

public class Cliente extends Persona {

    private String idCliente; // ID interno del cliente (CL-XXXX)
    private ArrayList<Cuenta> cuentas;

    // EL CONSTRUCTOR DEBE REFLEJAR EL CAMPO 'IDENTIFICACION' QUE ES EL DNI
    // El 'idCliente' es el último argumento.
    public Cliente(String dni, String nombre, String direccion, 
                    String telefono, String email, String idCliente) {

        // Llama al constructor de Persona, pasando el DNI/ID al super
        super(dni, nombre, direccion, telefono, email); 

        if (!Validaciones.validarCodigoCliente(idCliente)) {
            throw new IllegalArgumentException("ID de cliente inválido. Formato requerido: CL-XXXX");
        }

        this.idCliente = idCliente;
        this.cuentas = new ArrayList<>();
    }

    // Getters

    public ArrayList<Cuenta> getCuentas() {
        return cuentas;
    }
    
    // 2. MODIFICACIÓN CRUCIAL: Retorna el DNI/ID del cliente (lo que el Controlador espera)
    // Esto funciona SOLO SI tu clase Persona tiene un método public String getDni()
    public String getIdentificacion() {
        // ASUMIMOS que la clase Persona tiene un método getDni()
        return super.getDni(); 
    }

    public String getIdCliente() { return idCliente; }
    
    public Cuenta getCuenta() {
        if (cuentas == null || cuentas.isEmpty()) {
            return null;
        }
        return cuentas.get(0);
    }

    //Setters

    public void setIdCliente(String idCliente) {
        if (!Validaciones.validarCodigoCliente(idCliente)) {
            throw new IllegalArgumentException("ID de cliente inválido. Formato CL-XXXX");
        }
        this.idCliente = idCliente;
    }
    
    public void agregarCuenta(Cuenta cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta no puede ser nula.");
        }
        cuentas.add(cuenta);
    }
    
    public float getSaldoTotal() {
        float total = 0;
        for (Cuenta c : cuentas) total += c.getSaldo();
        return Math.round(total * 100) / 100f;
    }

    public void mostrarResumenCuentas() {
        System.out.println("\n--- CUENTAS DEL CLIENTE " + nombre + " ---");
        if (cuentas.isEmpty()) {
            System.out.println("Este cliente no tiene cuentas registradas.");
            return;
        }
        for (Cuenta c : cuentas) {
            System.out.println(c.getNumero() + " - Saldo: S/ " + c.getSaldo());
        }
    }
}
