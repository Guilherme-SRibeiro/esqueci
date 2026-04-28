package br.ulbra.dao;

import br.ulbra.model.Equipamento;
import java.util.List;

public interface EquipamentoDAO {

    void inserir(Equipamento e);
    List<Equipamento> listar();
    void atualizar(Equipamento e);
    void deletar(int id);
} 