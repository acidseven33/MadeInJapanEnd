package br.unicentro.appestudantes.controller;

import br.unicentro.appestudantes.model.Carro;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FavoritosTest {

    private ObservableList<Carro> listaFavoritos;

    @BeforeEach
    void setUp() {
        listaFavoritos = FXCollections.observableArrayList();
    }

    @Test
    void testListaFavoritosInicialmenteVazia() {
        assertTrue(listaFavoritos.isEmpty(), "A lista de favoritos deve iniciar vazia");
    }

    @Test
    void testAdicionarCarroFavorito() {
        Carro carro = new Carro("Toyota", "Supra", 57000, 1978);
        listaFavoritos.add(carro);

        assertFalse(listaFavoritos.isEmpty(), "A lista não deve estar vazia após adicionar um carro");
        assertEquals(1, listaFavoritos.size(), "A lista deve conter exatamente 1 carro");
        assertEquals(carro, listaFavoritos.get(0), "O carro adicionado deve ser o mesmo recuperado da lista");
    }

    @Test
    void testRemoverCarroFavorito() {
        Carro carro = new Carro("Nissan", "Skyline R32", 50000, 1989);
        listaFavoritos.add(carro);
        listaFavoritos.remove(carro);

        assertTrue(listaFavoritos.isEmpty(), "A lista deve estar vazia após remover o único carro");
    }

    @Test
    void testNaoAdicionarDuplicados() {
        Carro carro = new Carro("Mazda", "RX-7", 27841, 1991);
        listaFavoritos.add(carro);

        // Tenta adicionar o mesmo carro novamente
        if (!listaFavoritos.contains(carro)) {
            listaFavoritos.add(carro);
        }

        assertEquals(1, listaFavoritos.size(), "A lista não deve permitir carros duplicados");
    }
}
