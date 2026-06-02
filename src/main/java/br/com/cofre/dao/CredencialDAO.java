package br.com.cofre.dao;

import br.com.cofre.model.Credencial;
import br.com.cofre.model.CredencialBancoDados;
import br.com.cofre.model.CredencialServidor;
import br.com.cofre.model.CredencialWeb;
import br.com.cofre.model.TipoCredencial;
import br.com.cofre.security.PasswordCipher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CredencialDAO {
    public List<CredencialRegistro> listar() {
        String sql = """
                SELECT id, tipo, titulo, usuario, senha_criptografada, campo_principal, campo_secundario
                FROM credenciais
                ORDER BY titulo
                """;
        List<CredencialRegistro> registros = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                registros.add(mapear(resultSet));
            }
            return registros;
        } catch (SQLException e) {
            throw new IllegalStateException("Nao foi possivel consultar as credenciais.");
        }
    }

    public void inserir(Credencial credencial) {
        String sql = """
                INSERT INTO credenciais (tipo, titulo, usuario, senha_criptografada, campo_principal, campo_secundario)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencherStatement(statement, credencial);
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    credencial.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Nao foi possivel cadastrar a credencial.");
        }
    }

    public void atualizar(Credencial credencial) {
        String sql = """
                UPDATE credenciais
                SET tipo = ?, titulo = ?, usuario = ?, senha_criptografada = ?, campo_principal = ?, campo_secundario = ?
                WHERE id = ?
                """;

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            preencherStatement(statement, credencial);
            statement.setInt(7, credencial.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Nao foi possivel atualizar a credencial.");
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM credenciais WHERE id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Nao foi possivel excluir a credencial.");
        }
    }

    private void preencherStatement(PreparedStatement statement, Credencial credencial) throws SQLException {
        statement.setString(1, credencial.getTipo().name());
        statement.setString(2, credencial.getTitulo());
        statement.setString(3, credencial.getUsuario());
        statement.setString(4, PasswordCipher.encrypt(credencial.getSenhaParaUso()));
        statement.setString(5, credencial.getCampoPrincipal());
        statement.setString(6, credencial.getCampoSecundario());
    }

    private CredencialRegistro mapear(ResultSet resultSet) throws SQLException {
        TipoCredencial tipo = TipoCredencial.valueOf(resultSet.getString("tipo"));
        String senhaCriptografada = resultSet.getString("senha_criptografada");
        String senha = PasswordCipher.decrypt(senhaCriptografada);
        Credencial credencial;

        if (tipo == TipoCredencial.WEB) {
            credencial = new CredencialWeb(
                    resultSet.getInt("id"),
                    resultSet.getString("titulo"),
                    resultSet.getString("usuario"),
                    senha,
                    resultSet.getString("campo_principal")
            );
        } else if (tipo == TipoCredencial.SERVIDOR) {
            credencial = new CredencialServidor(
                    resultSet.getInt("id"),
                    resultSet.getString("titulo"),
                    resultSet.getString("usuario"),
                    senha,
                    resultSet.getString("campo_principal"),
                    resultSet.getString("campo_secundario")
            );
        } else {
            credencial = new CredencialBancoDados(
                    resultSet.getInt("id"),
                    resultSet.getString("titulo"),
                    resultSet.getString("usuario"),
                    senha,
                    resultSet.getString("campo_principal"),
                    Integer.parseInt(resultSet.getString("campo_secundario"))
            );
        }

        return new CredencialRegistro(credencial, senhaCriptografada);
    }
}
