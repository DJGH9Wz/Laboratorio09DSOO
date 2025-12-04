package com.banco.controlador;

import com.banco.modelo.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional; 

public class ControladorBancoGUI {

    private final Banco banco;

    public ControladorBancoGUI(Banco banco) {
        this.banco = banco;
    }

    public Usuario buscarUsuario(String nombre) {
        return banco.buscarUsuario(nombre);
    }
    
    // ... (Métodos 2. Operaciones Bancarias se mantienen igual) ...

    // ===============================================
    // 3. MÉTODOS DE GESTIÓN DE EVENTOS (Menú Cliente/Empleado/Admin)
    //    Cita (NO EXISTE) -> Reemplazada por Atencion
    // ===============================================

    
    public List<Transaccion> obtenerMovimientosCuenta(Cuenta cuenta) {

        if (cuenta == null) {
            return new ArrayList<>();
        }

        // Si la clase Cuenta tiene un método getMovimientos()
        try {
            return cuenta.getMovimientos();
        } catch (Exception e) {
            // Ignorar y probar siguiente
        }

        // Si la lógica de movimientos está centralizada en Banco
        if (banco != null) {
            return banco.obtenerMovimientosPorCuenta(cuenta);
        }

        return new ArrayList<>();
    }
        
    /**
     * El cliente registra un nuevo evento (Atención futura).
     */
    public boolean registrarEventoCliente(UsuarioCliente uc, LocalDate fecha, String motivo) {
        // La lógica en Banco deberá crear un objeto Atencion con estado "Pendiente"
        System.out.println("DEBUG: Registrando evento/solicitud para " + uc.getCliente().getNombre() + " el " + fecha);
        return true; 
    }

    /**
     * El empleado consulta y gestiona eventos pendientes (Atenciones).
     */
    public List<Atencion> obtenerEventosPendientes(UsuarioEmpleado ue) {
        // En tu lógica de Banco, esto devolvería objetos Atencion con estado "Pendiente".
        System.out.println("DEBUG: Obteniendo eventos pendientes del empleado " + ue.getEmpleado().getNombre());
        return List.of(); 
    }

    /**
     * El empleado registra una atención completada.
     */
    public boolean registrarAtencionCompletada(String idCliente, String descripcion) {
        // Lógica para marcar la atención como completada en Banco
        System.out.println("DEBUG: Registrando atención completada para cliente " + idCliente);
        return true; 
    }

    /**
     * El administrador gestiona todos los eventos (Atenciones).
     */
    public List<Atencion> obtenerTodosEventos() {
        // Devuelve una lista de todos los objetos Atencion
        System.out.println("DEBUG: Obteniendo todos los eventos/atenciones del sistema.");
        return List.of(); 
    }
    
    /**
     * Consultar historial de eventos/atenciones (para Empleado).
     */
    public List<Atencion> historialAtenciones() {
        // Llama al Banco para obtener todas las atenciones registradas.
        System.out.println("DEBUG: Consultando historial completo de atenciones.");
        return List.of();
    }
    
    public boolean crearNuevoUsuario(String dni, String nombre, String direccion, String telefono, String email, String tipoPersona) {
        
        if (tipoPersona.equalsIgnoreCase("Cliente")) {
            
            // EL CONTROLADOR DELEGA LA TAREA AL MÉTODO DEL MODELO
            // (La validación y la excepción se manejan en el Modelo)
            return banco.agregarNuevoCliente(dni, nombre, direccion, telefono, email);
            
        }
        
        // Manejo para otros tipos de usuario (Empleado, Admin)
        return false; 
    }
    
    public Cliente buscarCliente(String idCliente) {
        return banco.buscarClientePorId(idCliente);
    }
    
    
    
    public String abrirCuenta(String idCliente, float montoInicial) {
        Cliente cliente = buscarCliente(idCliente);

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente no encontrado o ID inválido.");
        }

        java.util.ArrayList<Cliente> titulares = new java.util.ArrayList<>();
        titulares.add(cliente);

        // Llamada al método existente en el Modelo
        com.banco.modelo.Cuenta nuevaCuenta = banco.crearCuenta(titulares, montoInicial);

        // Asegúrate de que la clase Cliente tiene el método agregarCuenta(Cuenta)
        cliente.agregarCuenta(nuevaCuenta);

        return nuevaCuenta.getNumero(); // Devuelve el número de cuenta para confirmación
    }
    
    public boolean realizarDeposito(Cuenta cuenta, float monto, Cliente clienteQueDeposita) {
        
        // 1. Validación de Pre-condiciones
        if (cuenta == null || clienteQueDeposita == null || monto <= 0) {
            System.err.println("Error: Cuenta, Cliente o Monto no válidos.");
            return false;
        }
        
        // La validación de Validaciones.validarMonto(monto) ya se realiza en la Vista, 
        // pero se mantiene aquí como un doble check de seguridad.
        if (!Validaciones.validarMonto(monto)) {
            System.err.println("Error: El monto no cumple con las reglas de Validaciones.");
            return false;
        }

        try {
            // *** CONSIDERACIÓN DE EMPLEADO ***
            // Como esta ventana se abre desde el menú del cliente, asumimos que no hay un 
            // empleado asociado a la transacción (o el empleado es 'self-service').
            
            Empleado empleadoAsociado = null; 
            
            // 2. Crear el objeto Deposito (Transacción)
            Deposito deposito = new Deposito(monto, cuenta, clienteQueDeposita, empleadoAsociado);
            // 3. Ejecutar la lógica de negocio (Modelo)
            // Esto llama a Deposito.procesar(), que a su vez llama a cuenta.acreditar(monto)
            // y registra la Transaccion.
            // 4. Devolver resultado

            return deposito.procesar();

        } catch (Exception e) {
            // Manejo de excepciones (ej. error de base de datos o lógica de Cuenta)
            System.err.println("Error grave al procesar el depósito en el controlador: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    
    }
    
    
   
}
