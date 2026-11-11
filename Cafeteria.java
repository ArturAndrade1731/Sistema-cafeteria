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

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void cadastrarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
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

    public void fazerPedido(Cafe cafe) {
        if (!cardapio.contains(cafe)) {
            throw new IllegalArgumentException("O café escolhido não está no cardápio.");
        }

        Pedido pedido = new Pedido(cafe);
        pedidos.add(pedido);
        lucro += pedido.getLucro();
        pedido.vender();
    }

    public void listarCardapio() {
        System.out.println("Cardápio da Cafeteria " + nomeCafeteria + ":");
        if (cardapio.isEmpty()) {
            System.out.println("Nenhum café cadastrado.");
            return;
        }
        for (int i = 0; i < cardapio.size(); i++) {
            Cafe cafe = cardapio.get(i);
            System.out.printf("%d - %s - R$ %.2f%n", i + 1, cafe.getNome(), cafe.getPreco());
        }
    }

    public void listarClientes() {
        System.out.println("Lista de Clientes:");
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getNome() + ", " + cliente.getIdade() + " anos");
        }
    }

    public void listarFuncionarios() {
        System.out.println("Lista de Funcionários:");
        for (Funcionario funcionario : funcionarios) {
            funcionario.informa();
        }
    }

    public void exibirLucro() {
        System.out.printf("Lucro acumulado: R$ %.2f%n", lucro);
    }
}
