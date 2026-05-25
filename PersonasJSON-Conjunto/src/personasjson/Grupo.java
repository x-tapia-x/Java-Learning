package personasjson;

import java.util.List;

public class Grupo {
	private String nombre;

	private List<Persona> personas;

	public Grupo() {
	}

	public Grupo(String nombre, List<Persona> personas) {
		this.nombre = nombre;
		this.personas = personas;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Persona> getPersonas() {
		return personas;
	}

	public void setPersonas(List<Persona> personas) {
		this.personas = personas;
	}


}
