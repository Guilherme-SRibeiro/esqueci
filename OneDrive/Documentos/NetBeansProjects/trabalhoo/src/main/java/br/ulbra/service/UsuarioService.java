package br.ulbra.service;

import br.ulbra.dao.UsuarioDAO;
import br.ulbra.dao.UsuarioDAOimpl;
import br.ulbra.model.Usuario;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioService {

    private UsuarioDAO dao = new UsuarioDAOimpl();

    public void salvar(Usuario u) {
        if (u.getNome() == null || u.getNome().isEmpty() ||
            u.getEmail() == null || u.getEmail().isEmpty()) {

            System.out.println("Campos obrigatórios");
        } else {
            dao.inserir(u);
        }
    }
    
    public void deletar(int id) {

    if (dao.existeChamadoPorUsuario(id)) {
        JOptionPane.showMessageDialog(null,
            "Não pode excluir: usuário possui chamados!");
        return;
    }

    dao.deletar(id);
   }

    public List<Usuario> listar() {
        return dao.listar();
    }

    public void atualizar(Usuario u) {
        dao.atualizar(u);
    }
}