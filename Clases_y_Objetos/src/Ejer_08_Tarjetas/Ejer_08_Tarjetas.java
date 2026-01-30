package Ejer_08_Tarjetas;

public class Ejer_08_Tarjetas {

	public static void main(String[] args) {
		Tarjeta t1 = new Tarjeta(12345, "Geison Tapia", "0123", 10);
		Tarjeta t2 = new Tarjeta(3232, "Franklin Bonilla", "0101", 9);
		Tarjeta t3 = new Tarjeta(5555, "Karol Trejos", "7676", 12);
		Tarjeta t4 = new Tarjeta(12345, "Geison Tapia", "0123", 10);

		if (t1.pagar(5, "1234", 1, 2027))
			System.out.println("1. Pagado con exito");
		else
			System.out.println("1. Error al pagar");

		if (t1.pagar(5, "123", 1, 2026))
			System.out.println("2. Pagado con exito");
		else
			System.out.println("2. Error al pagar");

		if (t1.pagar(5, "0123", 1, 2026))
			System.out.println("3. Pagado con exito");
		else
			System.out.println("3. Error al pagar");

		if (t3.pagar(3, "7676", 1, 2026))
			System.out.println("4. Pagado con exito");
		else
			System.out.println("4. Error al pagar");

		if (Tarjeta.mismaTarjeta(t1, t2)) {
			System.out.println("5. son la misma tarjeta");
		} else {
			System.out.println("5. no son la misma tarjeta");
		}

		if (Tarjeta.mismaTarjeta(t1, t4)) {
			System.out.println("6. son la misma tarjeta");
		} else {
			System.out.println("6. no son la misma tarjeta");
		}

		t3.bloquearDesbloquear();
		System.out.println(t1.toString());
		System.out.println(t2.toString());
		System.out.println(t3.toString());
		System.out.println(t4.toString());

		if (t3.pagar(6, "7676", 1, 2026))
			System.out.println("7. Pagado con exito");
		else {
			System.out.println("7. Error al pagar");
			System.out.println("Está bloqueada");
		}
		
		t3.bloquearDesbloquear();

		if (t3.pagar(7, "7676", 1, 2026))
			System.out.println("8. Pagado con exito");
		else
			System.out.println("8. Error al pagar");

		if (t3.pagar(5, "7676", 1, 2026))
			System.out.println("9. Pagado con exito");
		else
			System.out.println("9. Error al pagar");

		if (t1.pagar(5, "0123", 2, 2031))
			System.out.println("10. Pagado con exito");
		else {
			System.out.println("10. Error al pagar");
			System.out.println("Sobrepasa la fecha");
		}

		if (t1.pagar(5, "0123", 12, 2030))
			System.out.println("11. Pagado con exito");
		else
			System.out.println("11. Error al pagar");

		System.out.println(t1.toString());
		System.out.println(t2.toString());
		System.out.println(t3.toString());
		System.out.println(t4.toString());
		
		if (t1.pagar(5, "0123", 12, 2030))
			System.out.println("12. Pagado con exito");
		else
			System.out.println("12. Error al pagar - No hay saldo");
		
		if (t1.pagar(5, "1123", 12, 2030))
			System.out.println("Recargado con exito");
		else
			System.out.println("No se ha podido recargar");
		
		if (t1.recargar(5, "0123", 12, 2030))
			System.out.println("2. Recargado con exito");
		else
			System.out.println("2. No se ha podido recargar");
		
		if (t1.pagar(5, "0123", 12, 2030))
			System.out.println("13. Pagado con exito");
		else
			System.out.println("13. Error al pagar - No hay saldo");
		if (t1.pagar(5, "0123", 12, 2030))
			System.out.println("13. Pagado con exito");
		else
			System.out.println("13. Error al pagar - No hay saldo");
		
		System.out.println(t1.toString());
		System.out.println(t2.toString());
		System.out.println(t3.toString());
		System.out.println(t4.toString());
	}
}
