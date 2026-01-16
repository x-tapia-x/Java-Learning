package Ejer_05_Frutas_Clases;

public class Ejer_04_Frutas {
	public static void main(String[] args) {
		Fruta f1 = new Fruta("Mamey", "México", 8, 5, 6.5);
		Fruta f2 = new Fruta("Chirimoya", "India", 15, 2.5, 3.3);
		Fruta f3 = new Fruta("Manzana", "España", 20, 2, 3);
		Fruta f4 = new
				Fruta("Uva", "México", 100, 1, 0.5);

		f1.mostrarFruta();
		f2.mostrarFruta();
		f3.mostrarFruta();

		if (f1.equalsProcedencia(f2)) {
			System.out.println(f1.getNombreFruta() + " y " + f2.getNombreFruta() + " tienen la misma procedencia");
		}
		if (f1.equalsProcedencia(f4)) {
			System.out.println(f1.getNombreFruta() + " y " + f4.getNombreFruta() + " tienen la misma procedencia");
		}

		f3.rebajar(2.5);

		try {
			f1.vender(3);
			f2.vender(4);
			f3.vender(5);

			// f1.vender(4);
			// f1.vender(2);
			// si da error una fruta no sigue

			System.out.println("Beneficio Almacen: " + Fruta.getBeneficio() + "€");
			System.out.println();
			f1.mostrarFruta();
			f2.mostrarFruta();
			f3.mostrarFruta();
		} catch (ventaException e) {
			System.out.println(e.getMessage());
		}
	}
}
