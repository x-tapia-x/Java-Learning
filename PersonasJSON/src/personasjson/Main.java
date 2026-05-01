package personasjson;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws Exception {
		Aficion a1 = new Aficion("Leer", "Lectura de novelas hist�ricas");
		Aficion a2 = new Aficion("Senderismo", "Excursiones por la monta�a");

		Persona persona = new Persona("Ana", 30, Arrays.asList(a1, a2));

		ObjectMapper mapper = new ObjectMapper();

		// Escribir a JSON
		mapper.writerWithDefaultPrettyPrinter().writeValue(new File("persona.json"), persona);

		// Leer desde JSON
		Persona personaLeida = mapper.readValue(new File("salida.json"), Persona.class);
		System.out.println("Nombre le�do: " + personaLeida.getNombre() + personaLeida.getAficiones());
	}
}
