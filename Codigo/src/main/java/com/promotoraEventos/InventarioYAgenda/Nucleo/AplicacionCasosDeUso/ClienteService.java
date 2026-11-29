package com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Cliente;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorClientes;

public class ClienteService{
    
    private GestorClientes gestorClientes;

    

    public Cliente CrearNuevoCliente(String nombre, String contacto, double descuentoEnDecimales, int clasificacion){
        Cliente nuevoCliente = gestorClientes.RegistrarNuevoCliente(nombre, contacto, descuentoEnDecimales, clasificacion);
        return nuevoCliente;
    }

    public Cliente ActualizarCliente(Cliente clienteActualizandose, String nombre, String contacto, double descuentoEnDecimales){
        gestorClientes.ActualizarDatosCliente(clienteActualizandose, nombre, contacto, descuentoEnDecimales);
        return clienteActualizandose;
    }

}
