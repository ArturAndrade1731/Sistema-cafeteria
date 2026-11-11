public class Pedido {
    private final Cafe cafe;
    private final double custo;

    public Pedido(Cafe cafe) {
        if (cafe == null) {
            throw new IllegalArgumentException("O pedido precisa conter um café.");
        }
        this.cafe = cafe;
        this.custo = cafe.calcularCusto();
    }

    public double getLucro() {
        return cafe.getPreco() - custo;
    }

    public void vender() {
        cafe.preparar();
        System.out.printf("Vendendo %s por R$ %.2f (custo: R$ %.2f)%n",
                cafe.getNome(), cafe.getPreco(), custo);
    }
}
