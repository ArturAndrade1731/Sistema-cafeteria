package com.estudano.cafeteria.cardapio;

public class Cappuccino extends Cafe {
    public Cappuccino() {
        super("Cappuccino", 16.00,
                new IngredientesReceita("Café em grãos", 9),
                new IngredientesReceita("Leite", 120),
                new IngredientesReceita("Chocolate em pó", 10),
                new IngredientesReceita("Açúcar", 5));
    }

    @Override
    public void preparar() {
        System.out.println("Preparando Cappuccino: combinando café, leite vaporizado e espuma.");
    }
}
