package com.estudano.cafeteria.cardapio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cafe {
    private final String nomeDoCafe;
    private final double preco;
    private final List<IngredientesReceita> ingredientes;

    public Cafe(String nomeDoCafe, double preco, IngredientesReceita... ingredientes) {
        if (nomeDoCafe == null || nomeDoCafe.trim().isEmpty()) {
            throw new IllegalArgumentException("O café precisa ter um nome.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }

        this.nomeDoCafe = nomeDoCafe;
        this.preco = preco;
        this.ingredientes = new ArrayList<>();
        if (ingredientes != null) {
            Collections.addAll(this.ingredientes, ingredientes);
        }
    }

    public void adicionarIngredientes(Ingrediente ingrediente, double quantidade, boolean obrigatorio) {
        if (ingrediente == null) {
            throw new IllegalArgumentException("A receita precisa de um ingrediente válido.");
        }
        ingredientes.add(new IngredientesReceita(ingrediente.getNomeDoIngrediente(), quantidade));
    }

    public String getNome() {
        return nomeDoCafe;
    }

    public double getPreco() {
        return preco;
    }

    public List<IngredientesReceita> getIngredientes() {
        return Collections.unmodifiableList(ingredientes);
    }

    public void preparar() {
        System.out.println("Preparando " + nomeDoCafe + "...");
    }
}
