package com.estudano.cafeteria.cardapio;

public class Latte extends Cafe {
    public Latte() {
        super("Latte", 12.00,
                new IngredientesReceita("Café", 30),
                new IngredientesReceita("Leite", 160),
                new IngredientesReceita("Açúcar", 5));
    }

    @Override
    public void preparar() {
        System.out.println("Preparando Latte: extraindo café e vaporizando leite.");
    }
}
