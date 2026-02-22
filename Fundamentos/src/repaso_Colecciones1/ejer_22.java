package repaso_Colecciones1;

import java.util.ArrayList;

public class ejer_22 {
	public static void main(String[] args) {

		ArrayList<Persona> lista = new ArrayList<Persona>();
		lista.add(new Persona("Ana", 20));
		lista.add(new Persona("Luis", 25));
		
		for(Persona p : lista) {
		    System.out.println(p.getEdad());
		}
	}
}
