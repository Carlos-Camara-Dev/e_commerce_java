package e_commerce;

public abstract class Pagamento {
	private Cliente cliente;
	private Pedido Pedido;
	private double valor;
	
	public void processar(double valor) {}

	protected Cliente getCliente() {
		return cliente;
	}

	protected void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	protected Pedido getPedido() {
		return Pedido;
	}

	protected void setPedido(Pedido pedido) {
		Pedido = pedido;
	}

	protected double getValor() {
		return valor;
	}

	protected void setValor(double valor) {
		this.valor = valor;
	}
	
}
