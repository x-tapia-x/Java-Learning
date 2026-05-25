package personasjson;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws Exception {
		Aficion a1 = new Aficion("Leer", "Lectura de novelas históricas");
		Aficion a2 = new Aficion("Senderismo", "Excursiones por la montaña");
		Aficion a3 = new Aficion("Programación", "Desarrollar aplicaciones y aprender nuevas tecnologías");
		Aficion a4 = new Aficion("Gym", "Entrenamiento físico y mejora de la condición corporal");
		Aficion a5 = new Aficion("Ciclismo", "Recorridos en bicicleta por ciudad o rutas naturales");
		Aficion a6 = new Aficion("Videojuegos", "Jugar videojuegos de estrategia, acción o aventuras");

		Persona p1 = new Persona("Ana", 30, Arrays.asList(a1, a2));
		Persona p2 = new Persona("Pedro", 48, Arrays.asList(a4, a5, a1));
		Persona p3 = new Persona("Geison Tapia", 22, Arrays.asList(a3));
		Persona p4 = new Persona("Franklin", 48, Arrays.asList());
		Grupo grupo = new Grupo("Grupo 1", Arrays.asList(p1, p2, p3, p4));

		ObjectMapper mapper = new ObjectMapper();

		// Escribir a JSON
		mapper.writerWithDefaultPrettyPrinter().writeValue(new File("grupo.json"), grupo);

		// Leer desde JSON
		Grupo grupoLeido = mapper.readValue(new File("grupo.json"), Grupo.class);
		System.out.println("Grupo: " + grupoLeido.getNombre());
		ArrayList<Persona> personas = (ArrayList<Persona>) grupoLeido.getPersonas();
		for (Persona persona : personas) {
			System.out.println("Persona: " + persona.getNombre());
			System.out.println("Edad: " + persona.getEdad());
			ArrayList<Aficion> aficiones = (ArrayList<Aficion>) persona.getAficiones();
			for (Aficion aficion : aficiones) {
				System.out.println("Aficion: " + aficion.getNombre() + ": " + aficion.getDescripcion());
			}
		}
	}
}
