package e_commerce;

public class PagamentoPix extends Pagamento {

    @Override
    public void processar(double valor) {
        this.setValor(valor);
        System.out.println("Processando pagamento de R$" + this.getValor() + " com PIX.");
        System.out.println("Pagamento com PIX concluído!");
    }
}