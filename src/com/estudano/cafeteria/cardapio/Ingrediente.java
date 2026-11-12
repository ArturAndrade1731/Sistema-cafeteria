package com.estudano.cafeteria.cardapio;

public class Ingrediente {
    private final String nomeDoIngrediente;
    private final String unidadeDeMedida;
    private final double precoDoIngrediente;

    public Ingrediente(String nomeDoIngrediente, String unidadeDeMedida, double precoDoIngrediente) {
        if (nomeDoIngrediente == null || nomeDoIngrediente.trim().isEmpty()) {
            throw new IllegalArgumentException("O ingrediente precisa ter um nome.");
        }
        if (unidadeDeMedida == null || unidadeDeMedida.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a unidade de medida do ingrediente.");
        }
        if (precoDoIngrediente < 0) {
            throw new IllegalArgumentException("O custo por unidade não pode ser negativo.");
        }

        this.nomeDoIngrediente = nomeDoIngrediente;
        this.unidadeDeMedida = unidadeDeMedida;
        this.precoDoIngrediente = precoDoIngrediente;
    }

    public double getPrecoDoIngrediente() {
        return precoDoIngrediente;
    }

    public String getNomeDoIngrediente() {
        return nomeDoIngrediente;
    }

    public String getUnidadeDeMedida() {
        return unidadeDeMedida;
    }
}
