package br.unicentro.appestudantes.model;

import br.unicentro.appestudantes.model.Carro;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarroTest {

    @Test
    void testConstrutorEGetters() {
        Carro carro = new Carro("Toyota", "Supra", 57000, 1978);
        assertEquals("Toyota", carro.getMarca());
        assertEquals("Supra", carro.getModelo());
        assertEquals(57000, carro.getPreco());
        assertEquals(1978, carro.getAno());
    }

    @Test
    void testToStringFormatado() {
        Carro carro = new Carro("Nissan", "Skyline R32", 50000, 1989);
        String esperado = "Nissan Skyline R32 (1989) - R$ 50000.0";
        assertEquals(esperado, carro.toString());
    }
}
