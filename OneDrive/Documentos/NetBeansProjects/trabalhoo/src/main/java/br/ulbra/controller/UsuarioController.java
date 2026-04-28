package br.ulbra.controller;

import br.ulbra.model.Usuario;
import br.ulbra.service.UsuarioService;
import java.util.List;

public class UsuarioController {

    private UsuarioService service = new UsuarioService();

    public void salvar(String nome, String email, String senha) {
        Usuario u = new Usuario();
        u.setNome(nome);
        u.setEmail(email);
        u.setSenha(senha);

        service.salvar(u);
    }

    public List<Usuario> listar() {
        return service.listar();
    }

    public void atualizar(int id, String nome, String email, String senha) {
        Usuario u = new Usuario();
        u.setIdUsuario(id);
        u.setNome(nome);
        u.setEmail(email);
        u.setSenha(senha);

        service.atualizar(u);
    }

    public void deletar(int id) {
        service.deletar(id);
    }
    
    public void salvar(Usuario u) {
        service.salvar(u);
    }
 }