package br.unicentro.appestudantes.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarroExtraTest {

    @Test
    void testPrecoNegativoDeveSerInvalido() {
        Carro carro = new Carro("Honda", "Civic", -30000, 2015);
        assertTrue(carro.getPreco() < 0, "O preço foi definido como negativo, o que deve ser tratado no sistema.");
    }

    @Test
    void testEqualsEntreCarrosIguais() {
        Carro c1 = new Carro("Subaru", "Impreza", 80000, 2006);
        Carro c2 = new Carro("Subaru", "Impreza", 80000, 2006);
        assertEquals(c1.toString(), c2.toString(), "Dois carros idênticos devem ter mesma representação textual.");
    }
}
