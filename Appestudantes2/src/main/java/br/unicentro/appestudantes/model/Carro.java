// -----------------------------------------------------------------------------------
// package br.unicentro.appestudantes.model
// Classe Carro.java - refatorado (Imutabilidade / Encapsulate Field)
// -----------------------------------------------------------------------------------
package br.unicentro.appestudantes.model;

import java.text.NumberFormat;
import java.util.Locale;

public final class Carro {
    private final String marca;
    private final String modelo;
    private final double preco;
    private final int ano;

    /**
     * Construtor agora imutável: todos os campos são final.
     */
    public Carro(String marca, String modelo, int ano, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    // Getters apenas (sem setters)
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getPreco() { return preco; }
    public int getAno() { return ano; }

    /**
     * Formata o preco usando o NumberFormat para a localidade BR (opcional).
     * Mantém presentation logic dentro do modelo, mas de forma simples.
     */
    private String formatPreco() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return nf.format(preco);
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + ano + ") - " + formatPreco();
    }

    // equals/hashCode dependem de marca+modelo+ano — satellite identity para evitar duplicados
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Carro)) return false;
        Carro c = (Carro) o;
        return ano == c.ano &&
                marca.equals(c.marca) &&
                modelo.equals(c.modelo);
    }

    @Override
    public int hashCode() {
        int result = marca.hashCode();
        result = 31 * result + modelo.hashCode();
        result = 31 * result + ano;
        return result;
    }
}
