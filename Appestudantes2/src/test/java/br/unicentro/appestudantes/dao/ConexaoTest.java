package br.unicentro.appestudantes.dao;

import br.unicentro.appestudantes.dao.Conexao;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import static org.junit.jupiter.api.Assertions.*;

class ConexaoTest {

    @Test
    void testConexaoValida() {
        Connection conexao = Conexao.getConexao(
                "jdbc:postgresql://localhost:5432/MadeInJapan",
                "postgres",
                "@Edu5682"
        );
        assertNotNull(conexao);
    }

    @Test
    void testConexaoInvalida() {
        assertThrows(RuntimeException.class, () -> {
            Conexao.getConexao("jdbc:postgresql://localhost:9999/errado", "x", "y");
        });
    }
}
