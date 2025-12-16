package pruebas;

public class prueba_01 {

	public static void main(String[] args) {
		int nota = 12;
		assert nota <= 10 && nota >= 0 : "Nota no válida";
		System.out.println(nota);
	}

}
