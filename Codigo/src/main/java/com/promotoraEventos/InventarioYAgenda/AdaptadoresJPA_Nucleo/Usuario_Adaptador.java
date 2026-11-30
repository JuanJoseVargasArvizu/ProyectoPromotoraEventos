package com.promotoraEventos.InventarioYAgenda.AdaptadoresJPA_Nucleo;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Entidades.UsuarioEntidad;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.Usuario_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Usuario;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.Usuario_Repository;

@Component 
public class Usuario_Adaptador implements Usuario_Repository{
    private Usuario_JPA_Repository usuario_JPA_Repository;

    public Usuario_Adaptador(Usuario_JPA_Repository usuario_JPA_Repository) {
        this.usuario_JPA_Repository = usuario_JPA_Repository;
    }

    @Override
    public void GuardarUsuario(Usuario usuario) {
         if (ExistePorId(usuario.getNombre())) {
            ActualizarUsuario(usuario);
        }else{
            UsuarioEntidad usuarioConvertido = ConvertirObjetoUsuarioAEntidad(usuario);
            usuario_JPA_Repository.save(usuarioConvertido);
        }
    }

    @Override
    public void EliminarUsuario(Usuario usuario) {
        if(ExistePorId(usuario.getNombre())){
            usuario_JPA_Repository.deleteById(usuario.getNombre());
        }
    }

    @Override
    public void ActualizarUsuario(Usuario usuario) {
        // DE MOMENTO NO HAY CONDICIONES
        // UN USUARIO

        UsuarioEntidad usuarioConvertido = ConvertirObjetoUsuarioAEntidad(usuario);
        usuario_JPA_Repository.save(usuarioConvertido);
    }

    @Override
    public Usuario ObtenerPorId(String nombre) {
        if (!ExistePorId(nombre)) {
            throw new IllegalArgumentException("Usuario no existe");
        }

        UsuarioEntidad entidad = usuario_JPA_Repository.findById(nombre)
        .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + nombre));

        Usuario usuarioConvertido =  ConvertirEntidadUsuarioAObjeto(entidad);
        return usuarioConvertido;

    }

    @Override
    public ArrayList<Usuario> ObtenerTodos() {
        Iterable<UsuarioEntidad> entidadesUsuario = usuario_JPA_Repository.findAll();

        ArrayList<Usuario> usuarios = new ArrayList<>();

        for (UsuarioEntidad usuarioEntidad : entidadesUsuario) {
            
            usuarios.add(ConvertirEntidadUsuarioAObjeto(usuarioEntidad));

        }

        return usuarios;
    }

    @Override
    public boolean ExistePorId(String nombre) {
        return usuario_JPA_Repository.existsById(nombre);
    }

    private UsuarioEntidad ConvertirObjetoUsuarioAEntidad(Usuario objeto){
        String nombre = objeto.getNombre();
        String contraseña = objeto.getContraseña();
        String rol = objeto.getRol();

        UsuarioEntidad entidad = new UsuarioEntidad(nombre, contraseña, rol);
        return entidad;
    }

    private Usuario ConvertirEntidadUsuarioAObjeto(UsuarioEntidad entidad){
        String nombre = entidad.getNombre();
        String contraseña = entidad.getContraseña();
        String rol = entidad.getRol();

        Usuario usuarioConvertido = new Usuario(nombre, contraseña, rol);
        return usuarioConvertido;
    }



    
    
}
