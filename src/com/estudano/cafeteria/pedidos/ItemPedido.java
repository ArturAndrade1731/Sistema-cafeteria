package com.estudano.cafeteria.pedidos;

import com.estudano.cafeteria.cardapio.Cafe;

public class ItemPedido {
    private final Cafe cafe;
    private final int quantidade;

    public ItemPedido(Cafe cafe, int quantidade) {
        if (cafe == null) {
            throw new IllegalArgumentException("O item precisa conter um café.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        this.cafe = cafe;
        this.quantidade = quantidade;
    }

    public Cafe getCafe() {
        return cafe;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getSubtotal() {
        return cafe.getPreco() * quantidade;
    }
}
