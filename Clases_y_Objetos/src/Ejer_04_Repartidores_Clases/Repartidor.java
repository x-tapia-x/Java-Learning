package Ejer_04_Repartidores_Clases;

public class Repartidor {
	private int numId, numPedidos;
	private double ganancia = 0;

	private static int pedidosRealizados = 0;
	private static int totalRepartidores = 0;

	public Repartidor() {
		numId = totalRepartidores;
		totalRepartidores++;

	}

	public void realizarPedido(double importePedido, double propinas) {
		ganancia += importePedido * 0.2 + propinas;
		pedidosRealizados++;
		numPedidos++;
	}

	public void mostrarRepartidor() {
		System.out.println("Código: " + numId);
		System.out.println("Pedidos: " + numPedidos);
		System.out.println("Ganancia: " + ganancia + "€");
	}

	public static int getPedidosRealizados() {
		return pedidosRealizados;
	}

}
