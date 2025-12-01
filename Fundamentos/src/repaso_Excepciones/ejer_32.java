package repaso_Excepciones;

public class ejer_32 {

	public static void main(String[] args) {
		System.out.println(ejemplo());
	}

	public static int ejemplo() {
		try {
			return 5;
		} finally {
			System.out.println("Esto se ejecuta siempre");
		}
	}

}
