package TapiaGeisonR5R6;

// Geison Tapia

public class Pedido {
	private int numPedido;
	private double precio;
	private String codUser, destino;

	public Pedido() {
	}

	public Pedido(int numPedido, double precio, String codUser, String destino) {
		super();
		this.numPedido = numPedido;
		this.precio = precio;
		this.codUser = codUser;
		this.destino = destino;
	}

	public int getNumPedido() {
		return numPedido;
	}

	public double getPrecio() {
		return precio;
	}

	public String getCodUser() {
		return codUser;
	}

	public String getDestino() {
		return destino;
	}

	@Override
	public String toString() {
		return "Pedido [numPedido=" + numPedido + ", precio=" + precio + ", codUser=" + codUser + ", destino=" + destino
				+ "]";
	}

}
