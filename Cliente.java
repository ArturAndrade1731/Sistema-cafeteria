import java.util.ArrayList;

public class Cliente extends Pessoa {
    public Cliente(String nome, int idade) {
        super(nome, idade);
    }

    public ArrayList<Cliente> listaDeClientes() {
        return new ArrayList<>();
    }
}
