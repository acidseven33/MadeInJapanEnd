package br.unicentro.appestudantes.model;

import br.unicentro.appestudantes.model.Login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginTest {

    @Test
    void testSetEGetNome() {
        Login login = new Login();
        login.setNome("Eduardo");
        assertEquals("Eduardo", login.getNome());
    }

    @Test
    void testToStringContemNomeEId() {
        Login login = new Login(1, "Gustavo");
        String texto = login.toString();
        assertTrue(texto.contains("Gustavo"));
        assertTrue(texto.contains("usuarioID=1"));
    }
}
