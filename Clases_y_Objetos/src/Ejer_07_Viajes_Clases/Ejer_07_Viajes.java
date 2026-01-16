package Ejer_07_Viajes_Clases;

public class Ejer_07_Viajes {
	public static void main(String[] args) {
		Viaje v1 = new Viaje("Madrid", "Barcelona", 10, 15.5);
		Viaje v2 = new Viaje("España", "Francia", 12, 11);

		System.out.println(v1.toString());
		System.out.println(v2.toString());

		v1.reservarPlazas(3, 5);
		v1.reservarPlazas(2, 1);
		v1.reservarPlazas(1, 0);
		v1.reservarPlazas(0, 1);

		v2.reservarPlazas(2, 7);
		v2.reservarPlazas(4, 5);

		// PREGUNTAR BIEN
		v1.modificarPlazas(25);
		v2.modificarPlazas(10);

		System.out.println(v1.toString());
		System.out.println(v2.toString());

		System.out.println("Total recaudado: " + Viaje.getRecaudacion() + "€");
	}
}
