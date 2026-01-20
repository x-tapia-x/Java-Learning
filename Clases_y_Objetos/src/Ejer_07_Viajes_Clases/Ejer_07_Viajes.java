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
		
		if (v1.modificarPlazas(25)) {
			System.out.println("Se han modificado las plazas con exito --> v1");
		} else {
			System.out.println("error al modificar las plazas --> v1");
		}
		
		if (v2.modificarPlazas(9)) {
			System.out.println("Se han modificado las plazas con exito --> v2");
		} else {
			System.out.println("error al modificar las plazas --> v2");
		}

		System.out.println(v1.toString());
		System.out.println(v2.toString());

		System.out.println("Total recaudado: " + Viaje.getRecaudacion() + "€");
	}
}
