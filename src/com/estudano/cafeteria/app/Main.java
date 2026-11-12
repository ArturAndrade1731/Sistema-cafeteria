package com.estudano.cafeteria.app;

import com.estudano.cafeteria.Cafeteria;
import com.estudano.cafeteria.cardapio.Cafe;
import com.estudano.cafeteria.cardapio.IngredientesReceita;
import com.estudano.cafeteria.pedidos.ItemPedido;
import com.estudano.cafeteria.pedidos.Pedido;
import com.estudano.cafeteria.pessoas.Cliente;
import com.estudano.cafeteria.pessoas.Funcionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cafeteria cafeteria = new Cafeteria("Cafezes", "");
        Scanner scanner = new Scanner(System.in);
        String menu = String.join("\n",
                "------------------------------------",
                "1 - Cadastrar Funcionário",
                "2 - Listar Funcionários",
                "3 - Cadastrar Cliente",
                "4 - Listar Clientes",
                "5 - Ver Cardápio",
                "6 - Fazer Pedido",
                "7 - Adicionar Café ao Cardápio",
                "8 - Ver Lucro",
                "0 - Sair",
                "------------------------------------");

        while (true) {
            System.out.println(menu);
            System.out.print("Escolha uma opção: ");
            int opcao = lerInt(scanner);

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do funcionário: ");
                    String nomeFuncionario = scanner.nextLine();
                    System.out.print("Digite o cargo do funcionário: ");
                    String cargo = scanner.nextLine();
                    System.out.print("Digite o salário do funcionário: ");
                    double salario = lerDouble(scanner);
                    cafeteria.cadastrarFuncionario(new Funcionario(nomeFuncionario, cargo, salario));
                    System.out.println("Funcionário cadastrado com sucesso!");
                    break;
                case 2:
                    listarFuncionarios(cafeteria);
                    break;
                case 3:
                    System.out.print("Digite o nome do cliente: ");
                    String nomeCliente = scanner.nextLine();
                    System.out.print("Digite a idade do cliente: ");
                    int idadeCliente = lerInt(scanner);
                    cafeteria.cadastrarCliente(new Cliente(nomeCliente, idadeCliente));
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;
                case 4:
                    listarClientes(cafeteria);
                    break;
                case 5:
                    listarCardapio(cafeteria);
                    break;
                case 6:
                    fazerPedido(scanner, cafeteria);
                    break;
                case 7:
                    adicionarCafe(scanner, cafeteria);
                    break;
                case 8:
                    System.out.printf("Lucro acumulado: R$ %.2f%n", cafeteria.getLucro());
                    break;
                case 0:
                    System.out.println("Saindo...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void adicionarCafe(Scanner scanner, Cafeteria cafeteria) {
        System.out.print("Nome do café: ");
        String nome = scanner.nextLine();
        System.out.print("Preço de venda (R$): ");
        double preco = lerDouble(scanner);
        System.out.print("Quantidade de ingredientes: ");
        int quantidadeIngredientes = lerInt(scanner);
        if (quantidadeIngredientes < 0) {
            System.out.println("A quantidade de ingredientes não pode ser negativa.");
            return;
        }

        IngredientesReceita[] ingredientes = new IngredientesReceita[quantidadeIngredientes];
        for (int i = 0; i < quantidadeIngredientes; i++) {
            System.out.print("Nome do ingrediente " + (i + 1) + ": ");
            String nomeIngrediente = scanner.nextLine();
            System.out.print("Quantidade usada: ");
            double quantidade = lerDouble(scanner);
            ingredientes[i] = new IngredientesReceita(nomeIngrediente, quantidade);
        }

        cafeteria.adicionarCafe(new Cafe(nome, preco, ingredientes));
        System.out.println("Café adicionado ao cardápio com sucesso!");
    }

    private static void fazerPedido(Scanner scanner, Cafeteria cafeteria) {
        if (cafeteria.getClientes().isEmpty()) {
            System.out.println("Cadastre um cliente antes de fazer um pedido.");
            return;
        }
        if (cafeteria.getCardapio().isEmpty()) {
            System.out.println("Não há cafés disponíveis no cardápio.");
            return;
        }

        listarClientes(cafeteria);
        System.out.print("Número do cliente: ");
        int indiceCliente = lerInt(scanner) - 1;
        if (indiceCliente < 0 || indiceCliente >= cafeteria.getClientes().size()) {
            System.out.println("Opção de cliente inválida.");
            return;
        }
        Cliente cliente = cafeteria.getClientes().get(indiceCliente);

        List<ItemPedido> itens = new ArrayList<>();
        while (true) {
            listarCardapio(cafeteria);
            System.out.print("Número do café (0 para concluir o pedido): ");
            int escolha = lerInt(scanner);
            if (escolha == 0) {
                if (itens.isEmpty()) {
                    System.out.println("Adicione pelo menos um café ao pedido.");
                    continue;
                }
                break;
            }
            if (escolha < 1 || escolha > cafeteria.getCardapio().size()) {
                System.out.println("Opção de café inválida.");
                continue;
            }

            System.out.print("Quantidade: ");
            int quantidade = lerInt(scanner);
            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero.");
                continue;
            }
            itens.add(new ItemPedido(cafeteria.getCardapio().get(escolha - 1), quantidade));
        }

        double custoProducao = lerValorNaoNegativo(scanner,
                "Custo de produção fixo deste pedido (R$): ");
        Pedido pedido = cafeteria.fazerPedido(cliente, itens, custoProducao);
        for (ItemPedido item : pedido.getItens()) {
            item.getCafe().preparar();
            System.out.printf("%dx %s - R$ %.2f%n", item.getQuantidade(),
                    item.getCafe().getNome(), item.getSubtotal());
        }
        System.out.printf("Pedido de %s registrado: total R$ %.2f, custo de produção R$ %.2f, lucro R$ %.2f%n",
                cliente.getNome(), pedido.getTotal(), pedido.getCustoProducao(), pedido.getLucro());
    }

    private static void listarCardapio(Cafeteria cafeteria) {
        System.out.println("Cardápio da Cafeteria " + cafeteria.getNome() + ":");
        if (cafeteria.getCardapio().isEmpty()) {
            System.out.println("Nenhum café cadastrado.");
            return;
        }
        for (int i = 0; i < cafeteria.getCardapio().size(); i++) {
            Cafe cafe = cafeteria.getCardapio().get(i);
            System.out.printf("%d - %s - R$ %.2f%n", i + 1, cafe.getNome(), cafe.getPreco());
        }
    }

    private static void listarClientes(Cafeteria cafeteria) {
        System.out.println("Lista de Clientes:");
        if (cafeteria.getClientes().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (int i = 0; i < cafeteria.getClientes().size(); i++) {
            Cliente cliente = cafeteria.getClientes().get(i);
            System.out.printf("%d - %s, %d anos%n", i + 1, cliente.getNome(), cliente.getIdade());
        }
    }

    private static void listarFuncionarios(Cafeteria cafeteria) {
        System.out.println("Lista de Funcionários:");
        if (cafeteria.getFuncionarios().isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }
        for (Funcionario funcionario : cafeteria.getFuncionarios()) {
            System.out.printf("%s é %s e recebe R$ %.2f%n",
                    funcionario.getNome(), funcionario.getCargo(), funcionario.getSalario());
        }
    }

    private static int lerInt(Scanner scanner) {
        while (true) {
            String entrada = scanner.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.print("Digite um número inteiro válido: ");
            }
        }
    }

    private static double lerDouble(Scanner scanner) {
        while (true) {
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Digite um valor numérico válido: ");
            }
        }
    }

    private static double lerValorNaoNegativo(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            double valor = lerDouble(scanner);
            if (!Double.isNaN(valor) && !Double.isInfinite(valor) && valor >= 0) {
                return valor;
            }
            System.out.println("Digite um valor válido e não negativo.");
        }
    }
}
