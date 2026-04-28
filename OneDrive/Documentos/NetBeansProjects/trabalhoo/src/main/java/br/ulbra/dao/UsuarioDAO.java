package br.ulbra.dao;

import br.ulbra.model.Usuario;
import java.util.List;

public interface UsuarioDAO {

    void inserir(Usuario u);
    List<Usuario> listar();
    void atualizar(Usuario u);
    void deletar(int id);
    boolean existeChamadoPorUsuario(int id);
 }