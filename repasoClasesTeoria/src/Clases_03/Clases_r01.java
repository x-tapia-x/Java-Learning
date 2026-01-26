package Clases_03;

public class Clases_r01 {
	private String nombre;

	private static int alumnos;

	public Clases_r01() {
		nombre = "";
		alumnos++;
	}

	public boolean compararNombre(String nombre) {
		if (this.nombre.equals(nombre))
			return true;
		return false;
	}

	public boolean compararNombre2(String nombre) {
		if (nombre.equals(nombre))
			return true;
		return false;
	}
	
	public static int getAlumnos(Clases_r01 p) {

		p.nombre = "Geison";
		if (p.nombre.equals("")) {

		}
		return alumnos;

	}
	
	

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}
