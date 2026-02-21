package EjemplosColecciones.metodogenerico.Ejemplo3_DosTiposGenericos;

public class Main {
	public static void main(String[] args) {
		Par<String, Integer> persona = new Par<>("Geison", 25);
		System.out.println(persona.getPrimero());
		System.out.println(persona.getSegundo());
	}
}