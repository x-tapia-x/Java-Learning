package repaso_Colecciones1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

public class ejer_22 {

	public static void main(String[] args) {
		ArrayList<Persona> lista = new ArrayList<>();

		lista.add(new Persona("Ana", 30, LocalDate.of(1993, 2, 15), 'F'));
		lista.add(new Persona("Luis", 28, LocalDate.of(1995, 5, 20), 'M'));
		lista.add(new Persona("Juan", 25, LocalDate.now(), 'M'));
		lista.add(new Persona("Marta", 22, LocalDate.of(2001, 10, 10), 'F'));

		Iterator<Persona> it = lista.iterator();
		LocalDate hoy = LocalDate.now();
		while (it.hasNext()) {
			Persona p = it.next();
			if (p.fechaNacimiento.getDayOfMonth() == hoy.getDayOfMonth()
					&& p.fechaNacimiento.getMonth() == hoy.getMonth()) {
				p.cumplirAños();
			}
		}

		for (Persona p : lista) {
			System.out.println(p);
		}
	}
}
