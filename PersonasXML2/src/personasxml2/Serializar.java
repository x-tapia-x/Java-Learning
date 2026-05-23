package personasxml2;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import java.util.Arrays;

public class Serializar {
    public static void main(String[] args) throws Exception {
        Aficion a1 = new Aficion("Leer", "Lectura de novelas históricas");
        Aficion a2 = new Aficion("Senderismo", "Excursiones por la montaña");

        Persona persona = new Persona("Ana", 30, Arrays.asList(a1, a2));

        JAXBContext context = JAXBContext.newInstance(Persona.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        marshaller.marshal(persona, System.out); // Imprime XML por consola
    }
}
