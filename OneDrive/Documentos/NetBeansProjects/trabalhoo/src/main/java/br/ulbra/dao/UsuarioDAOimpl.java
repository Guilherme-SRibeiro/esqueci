package br.ulbra.dao;

import br.ulbra.model.Usuario;
import java.sql.*;
import java.util.*;

public class UsuarioDAOimpl implements UsuarioDAO {

    @Override
    public void inserir(Usuario u) {
        String sql = "INSERT INTO usuarios (nome, email, senha) VALUES (?, ?, ?)";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setString(1, u.getNome());
            s.setString(2, u.getEmail());
            s.setString(3, u.getSenha());
            s.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql);
             ResultSet rs = s.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setNome(rs.getString("nome"));
                u.setEmail(rs.getString("email"));
                u.setSenha(rs.getString("senha"));
                lista.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void atualizar(Usuario u) {
        String sql = "UPDATE usuarios SET nome=?, email=?, senha=? WHERE id_usuario=?";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setString(1, u.getNome());
            s.setString(2, u.getEmail());
            s.setString(3, u.getSenha());
            s.setInt(4, u.getIdUsuario());
            s.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario=?";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement s = c.prepareStatement(sql)) {

            s.setInt(1, id);
            s.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

@Override
public boolean existeChamadoPorUsuario(int id) {

    String sql = "SELECT COUNT(*) FROM chamado_tecnico WHERE id_usuario = ?";

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setInt(1, id);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}

public Usuario logar(String email, String senhaDigitada) {
    String sql = "SELECT * FROM usuarios WHERE email = ?";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, email);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                String senhaBanco = rs.getString("senha");
                if (senhaBanco.equals(senhaDigitada)) {
                    Usuario u = new Usuario();
                    u.setIdUsuario(rs.getInt("id_usuario"));
                    u.setNome(rs.getString("nome"));
                    u.setEmail(rs.getString("email"));
                    return u;
                }
            }
        }
    } catch (Exception e) {
        throw new RuntimeException("Erro no login: " + e.getMessage());
    }
    return null;
}


 }