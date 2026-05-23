package personasxml2;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class Serializar {
	public static void main(String[] args) throws Exception {
		Aficion a1 = new Aficion("Leer", "Lectura de novelas históricas");
		Aficion a2 = new Aficion("Senderismo", "Excursiones por la montaña");
		Aficion a3 = new Aficion("Programación", "Desarrollar aplicaciones y aprender nuevas tecnologías");
		Aficion a4 = new Aficion("Gym", "Entrenamiento físico y mejora de la condición corporal");
		Aficion a5 = new Aficion("Ciclismo", "Recorridos en bicicleta por ciudad o rutas naturales");
		Aficion a6 = new Aficion("Videojuegos", "Jugar videojuegos de estrategia, acción o aventuras");

		Persona persona = new Persona("Geison Tapia", 22, Arrays.asList(a3, a5));

		JAXBContext context = JAXBContext.newInstance(Persona.class);
		Marshaller marshaller = context.createMarshaller();
		marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

		marshaller.marshal(persona, System.out); // Imprime XML por consola
		marshaller.marshal(persona, new File("salida.xml")); // salida a fichero
	}
}
