package ejercicios.ejer02;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		alumnos.add(new Alumno("Carlos", "Cardenas", "ASIR2", 150));
		alumnos.add(new Alumno("Geison", "Tapia", "DAW1", 200));

		alumnos.add(new Puente("Franklin", "Bonilla", "DAW1", 100, "ASIR"));
		alumnos.add(new Puente("Karoll", "Guzman", "DAW1", 180, "FIN"));

		alumnos.add(new Extranjero("Fabricio", "Pozo", "ASIR2", 200, "Ecuador"));
		alumnos.add(new Extranjero("Adrian", "Camuñas", "ASIR2", 150, "Italia"));

		Iterator<Alumno> it = alumnos.iterator();

		while (it.hasNext()) {
			System.out.println(it.next());
		}
	}

}
