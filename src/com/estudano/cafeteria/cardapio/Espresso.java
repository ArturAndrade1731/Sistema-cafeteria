package com.estudano.cafeteria.cardapio;

public class Espresso extends Cafe {
    public Espresso() {
        super("Espresso", 8.00,
                new IngredientesReceita("Café em grãos", 9),
                new IngredientesReceita("Água", 30));
    }

    @Override
    public void preparar() {
        System.out.println("Preparando Espresso: extraindo café sob pressão.");
    }
}
