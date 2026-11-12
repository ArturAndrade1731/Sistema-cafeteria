package com.estudano.cafeteria.pedidos;

import com.estudano.cafeteria.pessoas.Cliente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {
    private final Cliente cliente;
    private final List<ItemPedido> itens;
    private final double custoProducao;

    public Pedido(Cliente cliente, List<ItemPedido> itens, double custoProducao) {
        if (cliente == null) {
            throw new IllegalArgumentException("O pedido precisa ter um cliente.");
        }
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa conter pelo menos um café.");
        }
        if (Double.isNaN(custoProducao) || Double.isInfinite(custoProducao) || custoProducao < 0) {
            throw new IllegalArgumentException("O custo de produção deve ser um valor válido e não negativo.");
        }
        if (itens.contains(null)) {
            throw new IllegalArgumentException("O pedido não pode conter itens inválidos.");
        }

        this.cliente = cliente;
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.custoProducao = custoProducao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public double getCustoProducao() {
        return custoProducao;
    }

    public double getTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public double getLucro() {
        return getTotal() - custoProducao;
    }
}
