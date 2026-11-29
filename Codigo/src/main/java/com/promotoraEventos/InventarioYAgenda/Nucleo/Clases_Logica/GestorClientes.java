package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.Cliente_Repository;

public class GestorClientes {

    private Cliente_Repository cliente_Repository;

    public GestorClientes(Cliente_Repository cliente_Repository) {
        this.cliente_Repository = cliente_Repository;
    }

    public void RegistrarNuevoCliente(String nombre, String contacto, double descuento, int tipo){
        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setNombre(nombre);
        nuevoCliente.setContacto(contacto);
        nuevoCliente.setDescuentoEnDecimales(descuento);
        nuevoCliente.setTipo(tipo);
        cliente_Repository.GuardarCliente(nuevoCliente);
    }

    public void ActualizarDatosCliente(int id, String nombre, String contacto, double descuentoEnDecimales){

        if (!cliente_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("Cliente no existe");
        }
        
        Cliente clienteActualizandose = cliente_Repository.ObtenerPorId(id);

        if ( !(descuentoEnDecimales <= 1.0) && !(descuentoEnDecimales >= 0.0) ) {
        }else{
            throw new IllegalArgumentException("Descuento en decimales invalido");
        }

        clienteActualizandose.setDescuentoEnDecimales(descuentoEnDecimales);
        clienteActualizandose.setNombre(nombre);
        clienteActualizandose.setContacto(contacto);
        
        cliente_Repository.GuardarCliente(clienteActualizandose);
    }

    public void EliminarCliente(int id){

        if (!cliente_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("Cliente no existe");
        }
        
        Cliente clienteSiendoEliminado = cliente_Repository.ObtenerPorId(id);

        cliente_Repository.EliminarCliente(clienteSiendoEliminado);
    }

    public ArrayList<Cliente> ObtenerTodos(){
        return cliente_Repository.ObtenerTodos();
    }

    public Cliente ObtenerClientePorId(int id){
        return cliente_Repository.ObtenerPorId(id);
    }


}
