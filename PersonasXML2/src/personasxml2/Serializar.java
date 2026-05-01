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
		Aficion a3;

		Persona p1 = new Persona("Ana", 30, Arrays.asList(a1, a2));

		a1 = new Aficion("Leer", "Lectura de novelas sobrenaturales");
		a2 = new Aficion("Senderismo", "Excursiones en la noche");
		a3 = new Aficion("Ciclismo", "Pasear las montañas");

		Persona p2 = new Persona("Franklin Bonilla", 22, Arrays.asList(a1, a2, a3));
		Persona p3 = new Persona("Geison Tapia", 22, Arrays.asList());
		Persona p4 = new Persona("Fabricio Pozo", 22, Arrays.asList(a3, a1));

		DAW1 clase = new DAW1(Arrays.asList(p1, p2, p3, p4));

		JAXBContext context = JAXBContext.newInstance(DAW1.class);
		Marshaller marshaller = context.createMarshaller();
		marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

		marshaller.marshal(clase, System.out); // Imprime XML por consola
		marshaller.marshal(clase, new File("persona.xml")); // salida a fichero
	}
}
