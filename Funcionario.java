import java.util.ArrayList;
public class Funcionario extends Pessoa {

    private String cargo;
    private double salario;

    public Funcionario(String nome, String cargo, double salario) {
        super(nome, 0); // Chama o construtor da classe Pessoa
        this.cargo = cargo;
        this.salario = salario;
    }

    public ArrayList<Funcionario> listaDeFuncionarios() {
        return new ArrayList<>();
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void informa() {
        System.out.println(super.getNome() + " é " + this.cargo + " e recebe R$" + this.salario);
    }
}
