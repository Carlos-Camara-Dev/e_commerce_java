package e_commerce;

public class PagamentoCartao extends Pagamento {

    @Override
    public void processar(double valor) {
        this.setValor(valor);
        System.out.println("Processando pagamento de R$" + this.getValor() + " com Cartão de Crédito.");
      
        System.out.println("Pagamento com Cartão aprovado!");
    }
}