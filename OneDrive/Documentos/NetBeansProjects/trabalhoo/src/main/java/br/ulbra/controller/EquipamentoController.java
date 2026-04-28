package br.ulbra.controller;

import br.ulbra.model.Equipamento;
import br.ulbra.service.EquipamentoService;
import java.util.List;

public class EquipamentoController {

    private EquipamentoService service = new EquipamentoService();

    public void salvar(String tag, String sala) {
        Equipamento e = new Equipamento();
        e.setTagPatrimonio(tag);
        e.setSala(sala);

        service.salvar(e);
    }

    public List<Equipamento> listar() {
        return service.listar();
    }

    public void deletar(int id) {
        service.deletar(id);
    }

    public void atualizar(int id, String tag, String sala) {
        Equipamento e = new Equipamento();
        e.setIdEquipamento(id);
        e.setTagPatrimonio(tag);
        e.setSala(sala);

        service.atualizar(e);
    }
 }