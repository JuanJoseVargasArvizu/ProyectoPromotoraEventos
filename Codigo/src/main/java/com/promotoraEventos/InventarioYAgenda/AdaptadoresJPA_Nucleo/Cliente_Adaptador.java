package com.promotoraEventos.InventarioYAgenda.AdaptadoresJPA_Nucleo;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Entidades.ClienteEntidad;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.Cliente_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Cliente;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.Cliente_Repository;

@Component 
public class Cliente_Adaptador implements Cliente_Repository {
    private Cliente_JPA_Repository cliente_JPA_Repository;

    public Cliente_Adaptador(Cliente_JPA_Repository cliente_JPA_Repository) {
        this.cliente_JPA_Repository = cliente_JPA_Repository;
    }

    @Override
    public Cliente GuardarCliente(Cliente cliente) {


        if (cliente_JPA_Repository.existsById(cliente.getId())) {
            ActualizarCliente(cliente);
        }

        ClienteEntidad clienteConvertido = ConvertirObjetoClienteAEntidad(cliente);
        clienteConvertido.setId(null);

        ClienteEntidad clienteEntidad = cliente_JPA_Repository.save(clienteConvertido);
        Cliente clienteActualizado = ConvertirEntidadClienteAObjeto(clienteEntidad);
        return clienteActualizado;
    }

    @Override
    public void EliminarCliente(Cliente cliente) {
        if(cliente_JPA_Repository.existsById(cliente.getId())){
            cliente_JPA_Repository.deleteById(cliente.getId());
        }
    }

    @Override
    public Cliente ActualizarCliente(Cliente cliente) {
        // DE momento no hay condiciones para actualizar
        // UN CLIENTE

        ClienteEntidad clienteConvertido = ConvertirObjetoClienteAEntidad(cliente);
        ClienteEntidad clienteEntidadNueva = cliente_JPA_Repository.save(clienteConvertido);
        Cliente clienteActualizado = ConvertirEntidadClienteAObjeto(clienteEntidadNueva);
        return clienteActualizado;

    }

    @Override
    public Cliente ObtenerPorId(int id) {

        ClienteEntidad clienteEntidad = cliente_JPA_Repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));

        Cliente clienteObtenido = ConvertirEntidadClienteAObjeto(clienteEntidad);
        return clienteObtenido;
        
    }

    @Override
    public ArrayList<Cliente> ObtenerTodos() {
        Iterable<ClienteEntidad> entidadesCliente = cliente_JPA_Repository.findAll();

        ArrayList<Cliente> clientes = new ArrayList<>();

        for (ClienteEntidad clienteEntidad : entidadesCliente) {
            
            clientes.add(ConvertirEntidadClienteAObjeto(clienteEntidad));

        }

        return clientes;

    }

    @Override
    public boolean ExistePorId(int id) {
        return cliente_JPA_Repository.existsById(id);
    } 

    private ClienteEntidad ConvertirObjetoClienteAEntidad(Cliente cliente){
        
        Integer id = cliente.getId();
        String nombre = cliente.getNombre();
        String contacto = cliente.getContacto();
        Integer tipo = cliente.getTipo();
        Double descuento = cliente.getDescuentoEnDecimales();

        ClienteEntidad clienteConvertido = new ClienteEntidad(id, nombre, contacto, descuento, tipo);
        return clienteConvertido;
    }
    
    private Cliente ConvertirEntidadClienteAObjeto(ClienteEntidad entidad){
        int id = entidad.getId();
        String nombre = entidad.getNombre();
        String contacto = entidad.getContacto();
        double descuento = entidad.getDescuentoEnDecimales();
        int tipo = entidad.getTipo();

        Cliente cliente = new Cliente(id, nombre, contacto, descuento, tipo);
        return cliente;
    }

}
