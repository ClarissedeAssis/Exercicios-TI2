package exercicio02.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import exercicio02.model.Pessoa;

public class PessoaDAO {

   
    private final String URL = "jdbc:postgresql://localhost:5432/exercicio2";
    private final String USER = "postgres";
    private final String PASSWORD = "123";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    
    public void inserir(Pessoa p) {
        String sql = "INSERT INTO pessoa (nome, idade) VALUES (?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setInt(2, p.getIdade());
            stmt.executeUpdate();

            System.out.println("Pessoa inserida com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

  
    public List<Pessoa> listar() {
        List<Pessoa> lista = new ArrayList<>();
        String sql = "SELECT * FROM pessoa";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pessoa p = new Pessoa(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("idade")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    
    public void atualizar(Pessoa p) {
        String sql = "UPDATE pessoa SET nome=?, idade=? WHERE id=?";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setInt(2, p.getIdade());
            stmt.setInt(3, p.getId());
            stmt.executeUpdate();

            System.out.println("Pessoa atualizada!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void excluir(int id) {
        String sql = "DELETE FROM pessoa WHERE id=?";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Pessoa excluída!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}