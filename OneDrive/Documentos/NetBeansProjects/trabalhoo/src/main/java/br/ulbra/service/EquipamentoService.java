package br.ulbra.service;

import br.ulbra.dao.EquipamentoDAO;
import br.ulbra.dao.EquipamentoDAOimpl;
import br.ulbra.model.Equipamento;
import java.util.List;

public class EquipamentoService {

    private EquipamentoDAO dao = new EquipamentoDAOimpl();

    public void salvar(Equipamento e) {
        if (e.getTagPatrimonio() == null || e.getTagPatrimonio().isEmpty()) {
            System.out.println("Tag obrigatória");
        } else {
            dao.inserir(e);
        }
    }

    public List<Equipamento> listar() {
        return dao.listar();
    }

    public void atualizar(Equipamento e) {
        dao.atualizar(e);
    }

    public void deletar(int id) {
        dao.deletar(id);
    }
 }