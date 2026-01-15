package Ejer_04_Repartidores_Clases;

public class Ejer_04_Repartidores {
	public static void main(String[] args) {

		Repartidor r1 = new Repartidor();
		r1.realizarPedido(100, 5);
		r1.realizarPedido(10, 3);

		Repartidor r2 = new Repartidor();
		r2.realizarPedido(60, 3);
		r2.realizarPedido(20, 2);

		Repartidor r3 = new Repartidor();
		r3.realizarPedido(80, 7);

		r1.mostrarRepartidor();
		System.out.println("-----------");
		r2.mostrarRepartidor();
		System.out.println("-----------");
		r3.mostrarRepartidor();
		System.out.println("-----------");
		System.out.println("Total pedidos Realizados: " + Repartidor.getPedidosRealizados());

	}
}
