package com.estudano.cafeteria;

import com.estudano.cafeteria.cardapio.Cafe;
import com.estudano.cafeteria.cardapio.Cappuccino;
import com.estudano.cafeteria.cardapio.Espresso;
import com.estudano.cafeteria.cardapio.Latte;
import com.estudano.cafeteria.pedidos.ItemPedido;
import com.estudano.cafeteria.pedidos.Pedido;
import com.estudano.cafeteria.pessoas.Cliente;
import com.estudano.cafeteria.pessoas.Funcionario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cafeteria {
    private final String nomeCafeteria;
    private final String endereco;
    private final List<Funcionario> funcionarios;
    private final List<Cliente> clientes;
    private final List<Cafe> cardapio;
    private final List<Pedido> pedidos;
    private double lucro;

    public Cafeteria(String nomeCafeteria, String endereco) {
        this.nomeCafeteria = nomeCafeteria;
        this.endereco = endereco;
        this.funcionarios = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.cardapio = new ArrayList<>();
        this.pedidos = new ArrayList<>();
        this.lucro = 0;
        adicionarCafe(new Latte());
        adicionarCafe(new Cappuccino());
        adicionarCafe(new Espresso());
    }

    public String getNome() {
        return nomeCafeteria;
    }

    public String getEndereco() {
        return endereco;
    }

    public void cadastrarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um cliente inválido.");
        }
        clientes.add(cliente);
    }

    public void cadastrarFuncionario(Funcionario funcionario) {
        if (funcionario == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um funcionário inválido.");
        }
        funcionarios.add(funcionario);
    }

    public List<Cliente> getClientes() {
        return Collections.unmodifiableList(clientes);
    }

    public List<Funcionario> getFuncionarios() {
        return Collections.unmodifiableList(funcionarios);
    }

    public void adicionarCafe(Cafe cafe) {
        if (cafe == null) {
            throw new IllegalArgumentException("Não é possível adicionar um café inválido.");
        }
        cardapio.add(cafe);
    }

    public List<Cafe> getCardapio() {
        return Collections.unmodifiableList(cardapio);
    }

    public double getLucro() {
        return lucro;
    }

    public Pedido fazerPedido(Cliente cliente, List<ItemPedido> itens, double custoProducao) {
        if (cliente == null || !clientes.contains(cliente)) {
            throw new IllegalArgumentException("O cliente precisa estar cadastrado na cafeteria.");
        }
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa conter pelo menos um café.");
        }
        for (ItemPedido item : itens) {
            if (item == null || !cardapio.contains(item.getCafe())) {
                throw new IllegalArgumentException("Todos os cafés do pedido devem estar no cardápio.");
            }
        }

        Pedido pedido = new Pedido(cliente, itens, custoProducao);
        pedidos.add(pedido);
        lucro += pedido.getLucro();
        return pedido;
    }

    public List<Pedido> getPedidos() {
        return Collections.unmodifiableList(pedidos);
    }
}
