package repasoClasesPractico.Clases_16;

public class Persona {
	private String nombre;
	private int edad;
	private boolean mayorEdad;
	private static int mayoresEdad;

	public Persona() {
	}

	public Persona(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
		mayorEdad = esMayor(edad);
	}

	private boolean esMayor(int edad) {
		if (edad < 18) {
			return false;
		}
		mayoresEdad++;
		return true;
	}

	public void cumplirAños() {
		edad++;
		if(!mayorEdad) {
			mayorEdad = esMayor(edad);
		}
	}

	public static int getMayoresEdad() {
		return mayoresEdad;
	}
}



