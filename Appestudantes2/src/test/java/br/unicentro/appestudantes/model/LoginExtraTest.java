package br.unicentro.appestudantes.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginExtraTest {

    @Test
    void testNomeNulo() {
        Login login = new Login();
        login.setNome(null);
        assertNull(login.getNome(), "O nome deve permanecer nulo se for atribuído como null.");
    }

    @Test
    void testAlterarNomeUsuario() {
        Login login = new Login();
        login.setNome("Gustavo");
        login.setNome("Eduardo");
        assertEquals("Eduardo", login.getNome(), "O nome deve ser atualizado corretamente após mudança.");
    }
}
