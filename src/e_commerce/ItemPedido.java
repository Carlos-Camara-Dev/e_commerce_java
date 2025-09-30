package e_commerce;

public class ItemPedido {
    private Produto produto;
    private int quantidade;
    private float preco;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = produto.getValor();
    }

    public double calcularSubtotal() {
        return this.quantidade * this.preco;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }
}