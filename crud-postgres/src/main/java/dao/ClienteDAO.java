package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;


public class ClienteDAO {

    // Ajuste aqui se seu banco/usuário/senha forem diferentes
    private static final String URL = "jdbc:postgresql://localhost:5432/aula_crud";
    private static final String USER = "postgres";
    private static final String PASS = "1234";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // CREATE
    public boolean inserir(Cliente c) {
        String sql = "INSERT INTO cliente (nome, email, idade) VALUES (?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNome());
            ps.setString(2, c.getEmail());

            if (c.getIdade() == null) ps.setNull(3, Types.INTEGER);
            else ps.setInt(3, c.getIdade());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
            return false;
        }
    }

    // READ (LISTAR)
    public List<Cliente> listar() {
        String sql = "SELECT id, nome, email, idade FROM cliente ORDER BY id";
        List<Cliente> lista = new ArrayList<>();

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setEmail(rs.getString("email"));

                int idade = rs.getInt("idade");
                c.setIdade(rs.wasNull() ? null : idade);

                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }

    // UPDATE
    public boolean atualizar(Cliente c) {
        String sql = "UPDATE cliente SET nome = ?, email = ?, idade = ? WHERE id = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNome());
            ps.setString(2, c.getEmail());

            if (c.getIdade() == null) ps.setNull(3, Types.INTEGER);
            else ps.setInt(3, c.getIdade());

            ps.setInt(4, c.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean excluir(int id) {
        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
            return false;
        }
    }
}
