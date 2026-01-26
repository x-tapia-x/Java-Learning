package Clases_15;

public class Main {
	public static void main(String[] args) {
		Persona p1 = new Persona("Luis", 30);
		Persona p2 = new Persona("Ana", 25);
		Persona p3 = new Persona("Julia", 15);
		Persona p4 = new Persona();
		Persona p5 = new Persona("Jose", 17);
		p2.cumplirAños();
		p5.cumplirAños();

		System.out.println(Persona.getMayoresEdad());
	}
}





















