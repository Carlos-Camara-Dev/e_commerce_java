package e_commerce;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private Cliente cliente;
    private final List<ItemPedido> itens; 
    private Pagamento formaPagamento;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>(); 
    }

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
    }
    
    public void adicionarItem(Produto produto, int quantidade) {
        ItemPedido novoItem = new ItemPedido(produto, quantidade);
        this.adicionarItem(novoItem); 
    }
    
    
    public double calcularTotal() {
        double total = 0.0;
        for (ItemPedido item : this.itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }
    
    public void setFormaPagamento(Pagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
    
    public void finalizarPedido() {
        if (formaPagamento != null) {
            double total = calcularTotal();
            System.out.println("Pedido finalizado para: " + cliente.getNome());
            System.out.println("Valor total: R$" + total);
            formaPagamento.processar(total);
        } else {
            System.out.println("Erro: Forma de pagamento ausente.");
        }
    }
}