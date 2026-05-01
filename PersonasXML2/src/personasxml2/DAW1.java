package personasxml2;

import java.util.List;
import jakarta.xml.bind.annotation.*;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class DAW1 {
	@XmlElementWrapper(name = "personas")
	@XmlElement(name = "persona")
	private List<Persona> personas;

	public DAW1() {
	}

	public DAW1(List<Persona> personas) {
		this.personas = personas;
	}

	public List<Persona> getPersonas() {
		return personas;
	}

	public void setPersonas(List<Persona> personas) {
		this.personas = personas;
	}

}
