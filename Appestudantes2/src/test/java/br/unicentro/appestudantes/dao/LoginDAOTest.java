package br.unicentro.appestudantes.dao;

import br.unicentro.appestudantes.dao.LoginDAO;
import br.unicentro.appestudantes.model.Login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginDAOTest {

    @Test
    void testInserirUsuarioValido() {
        LoginDAO dao = new LoginDAO();
        Login usuario = new Login();
        usuario.setNome("TesteJUnit");
        assertDoesNotThrow(() -> dao.inserir(usuario));
    }

    @Test
    void testInserirUsuarioNulo() {
        LoginDAO dao = new LoginDAO();
        assertThrows(Exception.class, () -> dao.inserir(null));
    }
}
