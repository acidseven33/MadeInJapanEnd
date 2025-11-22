// -----------------------------------------------------------------------------------
// package br.unicentro.appestudantes.dao
// Classe Conexao.java - refatorado (Rename Method + overload)
// -----------------------------------------------------------------------------------
package br.unicentro.appestudantes.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
  Refatoração aplicada:
  - Rename Method: getConexao -> getConnection (nomenclatura em inglês e mais usual em JDBC).
  - Overload: adiciona getConnection() sem parâmetros que usa as constantes de IConst.

*/
public class Conexao implements IConst {


    public static Connection getConexao(String stringDeConexao, String usuario, String senha) {
        return getConnection(stringDeConexao, usuario, senha);
    }

    /**
     * Novo nome mais claro e idiomático.
     */
    public static Connection getConnection(String url, String user, String password) {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao obter conexão com o banco de dados", e);
        }
    }

    /**
     * Overload que usa as constantes definidas em IConst, evitando repetição de parâmetros.
     */
    public static Connection getConnection() {
        return getConnection(IConst.stringDeConexao, IConst.usuario, IConst.senha);
    }
}
