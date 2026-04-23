package br.ulbra.dao;

import br.ulbra.model.Equipamento;
import java.sql.*;
import java.util.*;

public class EquipamentoDAOimpl implements EquipamentoDAO {

    public void inserir(Equipamento e) {
        String sql = "INSERT INTO equipamentos (tag_patrimonio, sala) VALUES (?, ?)";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setString(1, e.getTagPatrimonio());
            s.setString(2, e.getSala());
            s.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public List<Equipamento> listar() {
        List<Equipamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipamentos";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql);
             ResultSet rs = s.executeQuery()) {

            while (rs.next()) {
                Equipamento e = new Equipamento();
                e.setIdEquipamento(rs.getInt("id_equipamento"));
                e.setTagPatrimonio(rs.getString("tag_patrimonio"));
                e.setSala(rs.getString("sala"));
                lista.add(e);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return lista;
    }

    public void atualizar(Equipamento e) {
        String sql = "UPDATE equipamentos SET tag_patrimonio=?, sala=? WHERE id_equipamento=?";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setString(1, e.getTagPatrimonio());
            s.setString(2, e.getSala());
            s.setInt(3, e.getIdEquipamento());
            s.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM equipamentos WHERE id_equipamento=?";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setInt(1, id);
            s.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}