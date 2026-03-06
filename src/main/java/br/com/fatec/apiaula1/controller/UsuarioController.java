package br.com.fatec.apiaula1.controller;

import br.com.fatec.apiaula1.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private List<Usuario> listaUsuario = new ArrayList<>();

    @GetMapping()
    public List<Usuario> listar(){
        return listaUsuario;
    }

    @PostMapping()
    public ResponseEntity<Usuario> adicionarUsuario(@RequestBody Usuario usuario){
        listaUsuario.add(usuario);
        return ResponseEntity.status(201).body(usuario);
    }

    @GetMapping("/{indice}")
    public Usuario buscaIndice(@PathVariable int indice){
        return listaUsuario.get(indice);
    }

    @DeleteMapping("/{indice}")
    public ResponseEntity<Void> removeUsuario(@PathVariable int indice){
        listaUsuario.remove(indice);
        return ResponseEntity.noContent().build();
    }
}