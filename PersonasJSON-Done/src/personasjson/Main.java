package personasjson;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws Exception {
		Aficion a1 = new Aficion("Programación", "Desarrollar aplicaciones y aprender nuevas tecnologías");
		Aficion a2 = new Aficion("Gym", "Entrenamiento físico y mejora de la condición corporal");

		Persona persona = new Persona("Geison Tapia", 30, Arrays.asList(a1, a2));

		ObjectMapper mapper = new ObjectMapper();

		// Escribir a JSON
		mapper.writerWithDefaultPrettyPrinter().writeValue(new File("persona.json"), persona);

		// Leer desde JSON
		Persona personaLeida = mapper.readValue(new File("persona.json"), Persona.class);
		System.out.println("Nombre leído: " + personaLeida.getNombre() + personaLeida.getAficiones());
	}
}
