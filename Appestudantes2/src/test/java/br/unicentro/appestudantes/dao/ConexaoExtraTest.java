package br.unicentro.appestudantes.dao;

import org.junit.jupiter.api.Test;
import java.sql.Connection;
import static org.junit.jupiter.api.Assertions.*;

class ConexaoExtraTest {

    @Test
    void testAbrirMultiplasConexoes() {
        Connection c1 = Conexao.getConexao(
                "jdbc:postgresql://localhost:5432/MadeInJapan",
                "postgres",
                "@Edu5682"
        );
        Connection c2 = Conexao.getConexao(
                "jdbc:postgresql://localhost:5432/MadeInJapan",
                "postgres",
                "@Edu5682"
        );
        assertNotEquals(c1, c2, "Cada chamada deve retornar uma nova conexão ou referência independente.");
    }

    @Test
    void testFecharConexao() throws Exception {
        Connection conexao = Conexao.getConexao(
                "jdbc:postgresql://localhost:5432/MadeInJapan",
                "postgres",
                "@Edu5682"
        );
        conexao.close();
        assertTrue(conexao.isClosed(), "Após fechar, a conexão deve estar fechada.");
    }
}
