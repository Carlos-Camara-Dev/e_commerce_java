package main;
import e_commerce.*;

public class Main {
    public static void main(String[] args) {
        
        Loja minhaLoja = new Loja();
        minhaLoja.adicionarCliente(new Cliente(1, "João Silva", 59000111));
        minhaLoja.adicionarProduto(new Produto(101, "Mouse Gamer", "Mouse óptico com RGB", 150.00f));
        minhaLoja.adicionarProduto(new Produto(102, "Teclado Mecânico", "Teclado com switches blue", 350.50f));

        Cliente cliente = minhaLoja.buscarCliente(1);
        Produto mouse = minhaLoja.buscarProduto(101);
        Produto teclado = minhaLoja.buscarProduto(102);

        if (cliente != null && mouse != null && teclado != null) {
            Pedido pedido = new Pedido(cliente);
            pedido.adicionarItem(mouse, 1);
            pedido.adicionarItem(teclado, 2);
            
            Pagamento pagamento = new PagamentoCartao();
            pedido.setFormaPagamento(pagamento);
            pedido.finalizarPedido();
        }
    }
}