package com.promotoraEventos.InventarioYAgenda.AccesoDB;

import java.util.ArrayList;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.UsuarioService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Usuario;


@Controller 
@RequestMapping(path="/usuario")
public class UsuarioController {
     
    private UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping(path="/agregar")
    public @ResponseBody boolean AgregarUsuario(@RequestParam String nombre,
/* */                                           @RequestParam String contraseña,
/* */                                           @RequestParam String rol){
        usuarioService.AgregarNuevoUsuario(nombre, contraseña, rol);    
        return true;
    }

    @GetMapping(path = "/ObtenerTodos")
    public @ResponseBody ArrayList<Usuario> ObtenerUsuarios(){
        return usuarioService.ObtenerTodos();
    } 

    @GetMapping(path = "/ObtenerPorNombre")
    public @ResponseBody Usuario ObtenerClientePorId(@RequestParam String nombre){
        return usuarioService.ObtenerPorNombre(nombre);
    }

}
