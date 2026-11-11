import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cafeteria cafeteria = new Cafeteria("Cafezes", "");
        Scanner scanner = new Scanner(System.in);
        String menu = String.join("\n",
                "1 - Cadastrar Funcionário",
                "2 - Listar Funcionários",
                "3 - Cadastrar Cliente",
                "4 - Listar Clientes",
                "5 - Ver Cardápio",
                "6 - Fazer Pedido",
                "7 - Adicionar Café ao Cardápio",
                "8 - Ver Lucro",
                "0 - Sair");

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
                    cafeteria.listarFuncionarios();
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
                    cafeteria.listarClientes();
                    break;
                case 5:
                    cafeteria.listarCardapio();
                    break;
                case 6:
                    cafeteria.listarCardapio();
                    if (cafeteria.getCardapio().isEmpty()) {
                        break;
                    }
                    System.out.print("Digite o número do café desejado: ");
                    int escolha = lerInt(scanner) - 1;
                    if (escolha < 0 || escolha >= cafeteria.getCardapio().size()) {
                        System.out.println("Opção de café inválida.");
                        break;
                    }
                    cafeteria.fazerPedido(cafeteria.getCardapio().get(escolha));
                    break;
                case 7:
                    adicionarCafe(scanner, cafeteria);
                    break;
                case 8:
                    cafeteria.exibirLucro();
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
        System.out.print("Custo total de produção do café (R$): ");
        double custoTotal = lerDouble(scanner);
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

        cafeteria.adicionarCafe(new Cafe(nome, preco, custoTotal, ingredientes));
        System.out.println("Café adicionado ao cardápio com sucesso!");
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
}
