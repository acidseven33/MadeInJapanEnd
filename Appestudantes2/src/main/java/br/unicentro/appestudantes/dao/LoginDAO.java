// -----------------------------------------------------------------------------------
// package br.unicentro.appestudantes.dao
// Classe LoginDAO.java - refatorado (constante SQL + Extract Method)
// -----------------------------------------------------------------------------------
package br.unicentro.appestudantes.dao;

import br.unicentro.appestudantes.model.Login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/*
  Refatorações aplicadas:
  - Replace Magic String with Constant: SQL em constante PRIVADA.
  - Extract Method: preparação do PreparedStatement foi movida para um método privado
    buildInsertStatement(...) para deixar o método inserir() mais limpo.
*/
public class LoginDAO implements ILogin, IConst {
    private static final String SQL_INSERT_USUARIO = "INSERT INTO usuario(nome) VALUES (?)";

    public void inserir(Login usuario) throws SQLException {
        // Usa Conexao.getConnection() overload (refatorado).
        try (Connection conexao = Conexao.getConnection();
             PreparedStatement pstmt = buildInsertStatement(conexao, usuario)) {
            pstmt.executeUpdate();
        }
    }

    /**
     * Extrai a lógica de criação do PreparedStatement.
     * Facilita testes e leitura do método inserir().
     */
    private PreparedStatement buildInsertStatement(Connection conexao, Login usuario) throws SQLException {
        PreparedStatement pstmt = conexao.prepareStatement(SQL_INSERT_USUARIO);
        pstmt.setString(1, usuario.getNome());
        return pstmt;
    }
}
