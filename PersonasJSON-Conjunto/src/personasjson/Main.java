package personasjson;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws Exception {
		Aficion a1 = new Aficion("Programación", "Desarrollar aplicaciones y aprender nuevas tecnologías");
		Aficion a2 = new Aficion("Gym", "Entrenamiento físico y mejora de la condición corporal");

		Persona p1 = new Persona("Geison Tapia", 30, Arrays.asList(a1, a2));

		Grupo grupo = new Grupo("Grupo 1", Arrays.asList(p1));

		ObjectMapper mapper = new ObjectMapper();

		// Escribir a JSON
		mapper.writerWithDefaultPrettyPrinter().writeValue(new File("grupo.json"), grupo);

		// Leer desde JSON
		Grupo grupoLeido = mapper.readValue(new File("grupo.json"), Grupo.class);
		System.out.println("Nombre leído: " + grupoLeido.getNombre() + grupoLeido.getPersonas());
	}
}
