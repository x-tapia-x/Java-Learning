package repasoClasesPractico.Clases_02;

public class Persona {
	private String nombre;

	public Persona() {
	}

	public Persona(String nombre) {
		this.nombre = nombre;
	}

	void saludar() {
		System.out.println("Hola, soy " + nombre);
	}
}
