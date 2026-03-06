package br.com.fatec.apiaula1.service;

import br.com.fatec.apiaula1.model.Usuario;
import org.springframework.stereotype.Service

import java.util.ArrayList;
import java.util.List;

public class UsuarioService {
        private List<Usuario> listaUsuario = new ArrayList<>();

        public List<Usuario> listar(){
            return listaUsuario;
        }

        public Usuario adicionarUsuario(Usuario usuario){
            listaUsuario.add(usuario);
            return usuario;
        }

        public Usuario buscaIndice(int indice){
            if (indice < 0 || indice >= listaUsuario.size()){
                return null;
            }
            return listaUsuario.get(indice);
        }

        public Void removeUsuario(int indice){
            listaUsuario.remove(indice);
            return null;
        }
}
