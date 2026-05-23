package personasxml2;

import java.io.File;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

public class DesSerializar {

	public static void main(String[] args) throws Exception {
		JAXBContext context = JAXBContext.newInstance(DAW1.class);
		Unmarshaller unmarshaller = context.createUnmarshaller();

		DAW1 clase = (DAW1) unmarshaller.unmarshal(new File("persona.xml"));
		
		for (Persona p : clase.getPersonas()) {
			System.out.println(p.getNombre() + " - " + p.getEdad());
			if (p.getAficiones().size() == 0) {
				System.out.println("No tiene aficiones");
			} else {
				System.out.println("Aficiones: ");
				for (Aficion a : p.getAficiones()) {
					System.out.println(" - " + a.getNombre() + ": " + a.getDescripcion());
				}
			}
		}
	}

}
