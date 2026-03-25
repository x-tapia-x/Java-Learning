package ejercicioGymnasio;

import java.time.format.DateTimeParseException;
import java.util.LinkedList;

public class Gymnasio {

	public static void main(String[] args) {
		LinkedList<Socio> socios = new LinkedList<Socio>();

		try {
			// socios.add( new Preferente())

		} catch (DateTimeParseException e) {
			System.out.println("Error en la fecha");
		}

	}

	

}
