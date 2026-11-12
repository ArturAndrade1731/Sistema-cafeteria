package com.estudano.cafeteria.cardapio;

public class IngredientesReceita {
    private final String nomeIngrediente;
    private final double quantidade;

    public IngredientesReceita(String nomeIngrediente, double quantidade) {
        if (nomeIngrediente == null || nomeIngrediente.trim().isEmpty()) {
            throw new IllegalArgumentException("O ingrediente precisa ter um nome.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }

        this.nomeIngrediente = nomeIngrediente;
        this.quantidade = quantidade;
    }

    public void exibirIngredientes() {
        System.out.println("Ingrediente: " + nomeIngrediente + ", Quantidade: " + quantidade);
    }
}
